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
        Vec2 gridOrigin1 = new Vec2((float)(playerX - (playerX % 5)), (float)(playerY - (playerY % 5)));
        Vec2 gridOrigin2 = gridOrigin1.add(new Vec2(-1, 2));
        Vec2 gridOrigin3 = gridOrigin2.add(new Vec2(-2, -1));
        Vec2 gridOrigin4 = gridOrigin3.add(new Vec2(1, -2));
        Vec2 gridOrigin5 = gridOrigin2.add(new Vec2(2, 1));
        int[] offsets = IntStream.range(0, 5).map((a) -> (a - 2) * 5).toArray();

        for (int x : offsets) {
            for (int y : offsets) {
                Gizmos.line(new Vec3(gridOrigin1.x + x, minY, gridOrigin1.y + y).add(0.5),
                            new Vec3(gridOrigin1.x + x, maxY, gridOrigin1.y + y).add(0.5),
                            YELLOW,
                            THICK_WIDTH);
                Gizmos.line(new Vec3(gridOrigin2.x + x, minY, gridOrigin2.y + y).add(0.5),
                            new Vec3(gridOrigin2.x + x, maxY, gridOrigin2.y + y).add(0.5),
                            YELLOW,
                            THICK_WIDTH);
                Gizmos.line(new Vec3(gridOrigin3.x + x, minY, gridOrigin3.y + y).add(0.5),
                            new Vec3(gridOrigin3.x + x, maxY, gridOrigin3.y + y).add(0.5),
                            YELLOW,
                            THICK_WIDTH);
                Gizmos.line(new Vec3(gridOrigin4.x + x, minY, gridOrigin4.y + y).add(0.5),
                            new Vec3(gridOrigin4.x + x, maxY, gridOrigin4.y + y).add(0.5),
                            YELLOW,
                            THICK_WIDTH);
                Gizmos.line(new Vec3(gridOrigin5.x + x, minY, gridOrigin5.y + y).add(0.5),
                            new Vec3(gridOrigin5.x + x, maxY, gridOrigin5.y + y).add(0.5),
                            YELLOW,
                            THICK_WIDTH);
            }
        }
    }
}
