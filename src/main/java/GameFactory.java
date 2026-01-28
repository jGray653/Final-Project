import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.EntityFactory;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.Spawns;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.PhysicsComponent;
import com.almasb.fxgl.physics.box2d.dynamics.BodyType;

import static com.almasb.fxgl.dsl.FXGLForKtKt.entityBuilder;

public class GameFactory implements EntityFactory {
    @Spawns("player")
    public Entity newPlayer(SpawnData data) {

        PhysicsComponent physics = new PhysicsComponent();
        physics.setBodyType(BodyType.KINEMATIC);

        return entityBuilder(data)
                .type(EntityType.PLAYER)
                .viewWithBBox("ashmore.png")
                .with(new CollidableComponent(true))
                .with(physics)
                .with(new PlayerComponent())
                .build();
    }

    @Spawns("rockOne")
    public Entity newRockOne(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.ROCK)
                .viewWithBBox("rockOne.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("rockTwo")
    public Entity newRockTwo(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.ROCK)
                .viewWithBBox("rockTwo.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("redFlag")
    public Entity redFlag(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.FLAG)
                .viewWithBBox("flagRed.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("blueFlag")
    public Entity blueFlag(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.FLAG)
                .viewWithBBox("flagBlue.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("greenFlag")
    public Entity greenFlag(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.FLAG)
                .viewWithBBox("flagGreen.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("orangeFlag")
    public Entity orangeFlag(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.FLAG)
                .viewWithBBox("flagOrange.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("ropeFlat")
    public Entity ropeFlat(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.ROPE)
                .viewWithBBox("ropeHorizontal.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("ropeUp")
    public Entity ropeUp(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.ROPE)
                .viewWithBBox("ropeVertical.png")
                .with(new CollidableComponent(true))
                .build();
    }

    @Spawns("star")
    public Entity star(SpawnData data) {
        return entityBuilder(data)
                .type(EntityType.STAR)
                .viewWithBBox("star.png")
                .with(new CollidableComponent(true))
                .build();
    }
}
