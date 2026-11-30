/**
 * Architecture map for the Lecture 8 ports-and-adapters review.
 *
 * <h2>Domain</h2>
 * Tank, Tree and Bullet are entities. Direction, EntityMovement and LevelLayout
 * describe domain values. TankState and its implementations hold state-dependent
 * behavior. GameField provides world rules and implements the internal GameWorld
 * and ObstacleDetector ports. Movable, Shooter, Damageable, Obstacle and GameObject
 * are domain capabilities, not automatically external application ports.
 *
 * <h2>Application</h2>
 * Action is the command input port. MoveAction and ShootAction implement use cases;
 * CommandQueue dispatches them through the Consumer&lt;Action&gt; submission contract.
 * RandomTankSpawner orchestrates initial entity creation. LevelSource is the output
 * port for loading a layout. ControlStrategy is an internal controller contract,
 * not a platform API. KeyboardHandler and RandomController are driving adapters.
 *
 * <h2>Infrastructure and composition</h2>
 * GdxKeyboard adapts the Keyboard port. FileLevelSource adapts LevelSource to files;
 * RandomLevelSource is an alternative procedural adapter. GameFieldGraphics adapts
 * FieldListener notifications to presentation. The Drawable implementations and
 * GdxGameUtils render through libGDX. HealthBarDisplay and ToggleHealthBarsAction
 * belong to presentation behavior. GameDesktopLauncher adapts the framework
 * lifecycle. GameConstruction is the composition root and may know concrete types.
 *
 * <h2>Remaining boundaries</h2>
 * MainCycle mixes application orchestration with Batch, Disposable and Drawable.
 * A framework-independent application tick port and an external render loop would
 * separate these roles. Drawable itself is not that port: it exposes libGDX types.
 * GridPoint2, Vector2, MathUtils and Interpolation also reach the domain; independent
 * position values and interpolation inside rendering adapters would isolate it.
 * A field-observation port would decouple GameFieldGraphics from concrete GameField.
 * If health-bar toggling moves into application use cases, it needs an output port
 * instead of depending on concrete HealthBarDisplay. These are identified gaps,
 * not a claim that the current project fully implements Clean Architecture.
 *
 * <h2>Theory</h2>
 * <ul>
 * <li><a href="https://refactoring.guru/ru/design-patterns/state">State</a></li>
 * <li><a href="https://www.oreilly.com/library/view/software-architecture-patterns/9781491971437/ch01.html">Layered architecture</a></li>
 * <li><a href="https://habr.com/post/344164/">Ports and adapters</a></li>
 * <li><a href="https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html">Clean architecture</a></li>
 * </ul>
 */
package ru.mipt.bit.platformer;
