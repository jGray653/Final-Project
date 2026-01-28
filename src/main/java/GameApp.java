import com.almasb.fxgl.app.ApplicationMode;
import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.input.UserAction;
import com.almasb.fxgl.intelligence.gesturerecog.HandTrackingService;
import com.almasb.fxgl.physics.CollisionHandler;
import com.almasb.fxgl.physics.HitBox;
import javafx.scene.input.KeyCode;
import javafx.util.Duration;

import static com.almasb.fxgl.dsl.FXGL.*;

public class GameApp extends GameApplication {

    @Override
    protected void initSettings(GameSettings settings) {
        settings.addEngineService(HandTrackingService.class);
        settings.setTitle("Final Project");
        settings.setVersion("1.0");
        settings.setWidth(1280);
        settings.setHeight(800);
        settings.setApplicationMode(ApplicationMode.DEBUG);
    }

    private PlayerComponent playerCharacter;
    boolean moving = true;

    @Override
    protected void initInput() {
        getInput().addAction(new UserAction("Up") {
            @Override
            protected void onAction() {
                if (moving) {
                    playerCharacter.up();
                }
            }

            @Override
            protected void onActionEnd() { playerCharacter.stop();}
        }, KeyCode.W);

        getInput().addAction(new UserAction("Down") {
            @Override
            protected void onAction() {
                if (moving) {
                playerCharacter.down();
                }
            }

            @Override
            protected void onActionEnd() { playerCharacter.stop();}
        }, KeyCode.S);

        getInput().addAction(new UserAction("Left") {
            @Override
            protected void onAction() {
                if (moving) {
                    playerCharacter.left();
                }
            }

            @Override
            protected void onActionEnd() { playerCharacter.stop();}
        }, KeyCode.A);

        getInput().addAction(new UserAction("Right") {
            @Override
            protected void onAction() {
                if (moving) {
                    playerCharacter.right();
                }
            }

            @Override
            protected void onActionEnd() { playerCharacter.stop();}
        }, KeyCode.D);
    }


    @Override
    protected void initGame() {
        getGameScene().setBackgroundRepeat("backgroundtime.png");
        getGameWorld().addEntityFactory(new GameFactory());

        setLevelFromMap("tmx/Level1.tmx");

        initGameObjects();
        initScreenBounds();
    }

    @Override
    protected void initPhysics() {
        getPhysicsWorld().setGravity(0,0);

        getPhysicsWorld().addCollisionHandler(new CollisionHandler(EntityType.PLAYER, EntityType.ROCK) {
            @Override
            protected void onHitBoxTrigger(Entity player, Entity rock, HitBox boxA, HitBox boxB) {
                System.out.println("Player hit Rock");
                moving = false;

                runOnce(() -> moving = true, Duration.seconds(3));
            }
        });

        getPhysicsWorld().addCollisionHandler(new CollisionHandler(EntityType.PLAYER, EntityType.ROPE) {
            @Override
            protected void onHitBoxTrigger(Entity player, Entity rope, HitBox boxA, HitBox boxB) {
                System.out.println("Player hit Rope");
                moving = false;
                playerCharacter.getEntity().setPosition((playerCharacter.getEntity().getX()-1), (playerCharacter.getEntity().getY()-1));

                runOnce(() -> moving = true, Duration.seconds(1));
            }
        });

        getPhysicsWorld().addCollisionHandler(new CollisionHandler(EntityType.PLAYER, EntityType.STAR) {
            @Override
            protected void onHitBoxTrigger(Entity player, Entity star, HitBox boxA, HitBox boxB) {
                star.removeFromWorld();
            }
        });
    }

    private void initGameObjects() {
        Entity player = spawn("player", new SpawnData(32,64));
        playerCharacter = player.getComponent(PlayerComponent.class);
    }

    private void initScreenBounds() {
        Entity walls = entityBuilder()
                .type(EntityType.WALL)
                .collidable()
                .buildScreenBounds(150);

        getGameWorld().addEntity(walls);
    }

    @Override
    protected void initUI() {
        getService(HandTrackingService.class)
                .addInputHandler(hand -> {
                    if (moving) {
                        if (hand.getPoints().get(8).getX() < (hand.getPoints().get(0).getX() - 0.4)) {
                            getInput().mockKeyPress(KeyCode.D);
                        } else if (hand.getPoints().get(8).getX() > (hand.getPoints().get(0).getX() + 0.4)) {
                            getInput().mockKeyPress(KeyCode.A);
                        } else {
                            if (hand.getPoints().get(8).getY() < (hand.getPoints().get(0).getY() - 0.5)) {
                                getInput().mockKeyPress(KeyCode.W);
                            } else if (hand.getPoints().get(8).getY() > (hand.getPoints().get(0).getY() - 0.5)) {
                                getInput().mockKeyPress(KeyCode.S);
                            }
                        }
                    } else {
                        if (hand.getPoints().get(8).getX() < (hand.getPoints().get(0).getX() - 0.4)) {
                            getInput().mockKeyRelease(KeyCode.D);
                        } else if (hand.getPoints().get(8).getX() > (hand.getPoints().get(0).getX() + 0.4)) {
                            getInput().mockKeyRelease(KeyCode.A);
                        } else {
                            if (hand.getPoints().get(8).getY() < (hand.getPoints().get(0).getY() - 0.5)) {
                                getInput().mockKeyRelease(KeyCode.W);
                            } else if (hand.getPoints().get(8).getY() > (hand.getPoints().get(0).getY() - 0.5)) {
                                getInput().mockKeyRelease(KeyCode.S);
                            }
                        }
                    }
                });

        getService(HandTrackingService.class)
                .readyProperty()
                .subscribe(() -> System.out.println("Ready"));

        if(moving) {
            getService(HandTrackingService.class).start();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}