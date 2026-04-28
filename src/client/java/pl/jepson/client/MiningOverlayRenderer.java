package pl.jepson.client;

import java.util.stream.IntStream;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.core.SectionPos;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.ARGB;
import net.minecraft.util.debug.DebugValueAccess;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.renderer.debug.DebugRenderer;

@Environment(EnvType.CLIENT)
public class MiningOverlayRenderer implements DebugRenderer.SimpleDebugRenderer {
    private static final float THICK_WIDTH = 4.0F;
    private final Minecraft minecraft;
    private static final int YELLOW = ARGB.color(255, 255 - (16 * 0), 255 - (16 * 4), 0);
    
    public MiningOverlayRenderer(Minecraft minecraft) {
        this.minecraft = minecraft;
    }

    @Override
    public void emitGizmos(double _d, double _e, double _f, DebugValueAccess _debugValueAccess, Frustum _frustum, float _g) {
        Entity entity = this.minecraft.gameRenderer.getMainCamera().entity();
        float minY = this.minecraft.level.getMinY();
        float maxY = this.minecraft.level.getMaxY() + 1;
        double playerX = Math.floor(entity.position().x);
        double playerY = Math.floor(entity.position().z);
        Vec2[] gridOrigins = IntStream.range(0, 5)
            .mapToObj((a) -> new Vec2((float)(playerX - (1 * a) - (playerX >= 0
                                                                   ? playerX % 5
                                                                   : 5 + (playerX % 5))),
                                      (float)(playerY + (2 * a) - (playerY >= 0
                                                                   ? playerY % 5
                                                                   : 5 + (playerY % 5)))))
            .toArray(Vec2[]::new);
        int[] offsetsX = IntStream.range(0, 5).map((a) -> (a - 1) * 5).toArray();
        int[] offsetsY = IntStream.range(0, 5).map((a) -> (a - 2) * 5).toArray();

        for (int x : offsetsX) {
            for (int y : offsetsY) {
                for (Vec2 gridOrigin : gridOrigins) {
                    Gizmos.line(new Vec3(gridOrigin.x + x, minY, gridOrigin.y + y).add(0.5),
                                new Vec3(gridOrigin.x + x, maxY, gridOrigin.y + y).add(0.5),
                                YELLOW,
                                THICK_WIDTH);
                }
            }
        }
    }
}
