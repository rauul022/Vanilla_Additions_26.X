package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.custom.ButterLayerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ButterEvents {
    private ButterEvents() {}
    private static final double EPS=0.075;
    private static final double FLOOR_FACTOR=1.5;
    private static final double MAX_HORIZONTAL=0.65;
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        apply(event.getEntity());
    }
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof LivingEntity living && !(living instanceof Player)) apply(living);
    }
    private static void apply(LivingEntity p) {
        if (p.isSpectator() || (p instanceof Player player && player.getAbilities().flying) || p.isPassenger() || p.isInWater() || p.isInLava() || p.isShiftKeyDown()) return;
        Level l=p.level(); AABB b=p.getBoundingBox();
        boolean floor=false,wall=false;
        // Test actual bounding box overlap rather than treating a whole block as coated.
        for (int x=(int)Math.floor(b.minX-EPS);x<=(int)Math.floor(b.maxX+EPS);x++)
            for (int y=(int)Math.floor(b.minY-EPS);y<=(int)Math.floor(b.maxY+EPS);y++)
                for (int z=(int)Math.floor(b.minZ-EPS);z<=(int)Math.floor(b.maxZ+EPS);z++) {
                    BlockPos pos=new BlockPos(x,y,z); BlockState s=l.getBlockState(pos);
                    if (!(s.getBlock() instanceof ButterLayerBlock)) continue;
                    if (s.getValue(ButterLayerBlock.WATERLOGGED)) continue;
                    boolean xOverlap=b.maxX>x && b.minX<x+1, zOverlap=b.maxZ>z && b.minZ<z+1;
                    boolean yOverlap=b.maxY>y && b.minY<y+1;
                    floor |= p.onGround() && xOverlap && zOverlap && Math.abs(b.minY-y)<=EPS && ButterLayerBlock.hasFace(s,Direction.DOWN);
                    wall |= yOverlap && ((zOverlap && ((Math.abs(b.minX-x)<=EPS && ButterLayerBlock.hasFace(s,Direction.WEST)) || (Math.abs(b.maxX-(x+1))<=EPS && ButterLayerBlock.hasFace(s,Direction.EAST))))
                            || (xOverlap && ((Math.abs(b.minZ-z)<=EPS && ButterLayerBlock.hasFace(s,Direction.NORTH)) || (Math.abs(b.maxZ-(z+1))<=EPS && ButterLayerBlock.hasFace(s,Direction.SOUTH)))));
                }
        Vec3 v=p.getDeltaMovement();
        if (floor) {
            double speed=Math.sqrt(v.x*v.x+v.z*v.z);
            // Approximate low friction by restoring some velocity removed by the supporting block.
            // Never boost an already fast player or create movement from rest.
            if (speed>0.005 && speed<MAX_HORIZONTAL) {
                double f=Math.min(FLOOR_FACTOR,MAX_HORIZONTAL/speed);
                p.setDeltaMovement(v.x*f,v.y,v.z*f);
            }
        } else if (wall && !p.onGround() && v.y<0 && v.y>-0.65) {
            p.setDeltaMovement(v.x,Math.max(-0.65,v.y-0.045),v.z);
        }
    }
}
