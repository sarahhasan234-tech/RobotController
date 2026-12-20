package org.firstinspires.ftc.teamcode.mechanisms;

public class Information {

    /* A servo is a tiny electric motor that turns to an exact position rather than spinning completely around, and a left intake servo is a specific
    servo located on the left side of the robot used to move or open the mechanism that grabs game pieces.
    While a regular motor spins round and round forever (like a car tire), a servo is designed for precise, limited movement (like a steering wheel).
• Exact Positions: You tell a servo an exact angle to move to, like "Turn to 90 degrees."
• Holds Its Ground: Once it reaches that angle, it resists any outside force trying to push it out of place.
• Limited Range: Most standard servos can only turn back and forth between 0 and 180 degrees.
• Built-in Brain: It has a tiny internal sensor that constantly checks its own position to make sure it is at the exact angle you requested.
Servo: Great for steering, small claws, latches, and trapdoors because it moves to exact spots.
     */
    /*A CRServo stands for Continuous Rotation Servo, which is a hybrid device that looks like a servo but spins round and round forever like a regular motor.
It completely drops the "move to an exact angle" rule and replaces it with "spin continuously at a controlled speed."

Why do we use a CRServo?

In FTC, regular DC motors are powerful but big,
 heavy, and require large motor ports on your REV Hub.
 CRServos are tiny, lightweight, and plug into the smaller servo ports, making them perfect for smaller spinning mechanisms.

How do you control it in your code?

Because it spins continuously, you do not give it an angle position (like 90 degrees). Instead, you control it exactly like a regular motor using percentages from -1.0 to 1.0:
• 1.0 = Spin full speed forward (e.g., sucking a game piece into the robot).
• -1.0 = Spin full speed backward (e.g., spitting a game piece out of the robot).
• 0.0 = Stop spinning completely.*/


    /*  2. Why does it have an Ex (DcMotorEx)?
     • Extended Features: The Ex stands for Extended. DcMotorEx is a subclass of DcMotor in the FTC SDK that unlocks advanced control features.
   • Velocity Control: Regular DcMotor only lets you set power from -1.0 to 1.0. DcMotorEx allows you to set a precise velocity (in ticks per second or RPM), which is crucial for a launcher to keep a consistent wheel speed regardless of battery drop.
   • Advanced Monitoring: It allows you to read the motor's exact speed, monitor its current draw (amperage) to detect jams, and tweak PIDF coefficients for smoother performance.*/

    /*RUN_USING_ENCODER on a standard motor is like a basic cruise control meant
    for a family minivan on the highway. DcMotorEx gives you a racing-grade cruise control built specifically
    to handle violent, high-speed collisions with game blocks and balls.
     */


    /*Here is how the computer uses TPR to step-by-step calculate your speed:
1. Count the Ticks: The controller counts how many pulses occurred in one second (e.g., 1200 ticks per second).
2. Convert Ticks to Rotations: It divides those ticks by your TPR (28) to find the actual number of spins per second.

3. Convert Seconds to Minutes: Because engineering standards measure motor speeds per minute (RPM) rather than per second, it multiplies the result by 60.

ou need both a target velocity and a minimum velocity because motors cannot change speed instantly, and they slow down when they hit an object.
Think of it like a guy driving a car who needs to crash through a breakaway wooden fence:
• Target Velocity (The Cruise Control): The driver sets the cruise control to 60 MPH. This is the ideal speed he wants to maintain.
• Minimum Velocity (The Safety Gate): The driver says, "I will only drive through the fence if my car is moving at at least 55 MPH.
If the car slows down below that, I won't have enough power to break through, and I'll crash."

Because of how motors are physically mounted on a robot chassis, the motors on the left side are mirrored copies of the motors on the right side.
• If you apply a positive power to both sides without changing directions, the left wheels will spin forward, but the right wheels will spin backward (causing the robot to spin in circles).
• By setting the left motors to REVERSE and the right motors to FORWARD, you fix this mirroring issue.
 Now, when you send positive power to all four motors, the entire robot drives straight forward.

You configure this because the motor doesn't automatically know how to reach or maintain that target velocity on its own.
Giving a motor a target velocity without setting up
RUN_USING_ENCODER and PIDFCoefficients is like telling a person to
"drive exactly 60 MPH" but ripping the speedometer off their dashboard and gluing their foot to the gas pedal.
They have a goal, but no way to measure or adjust their speed to hit it.
Here is exactly what those two lines of code do to turn your target velocity into real, controlled physical movement:

1. RUN_USING_ENCODER turns on the "Brain"

By default, standard motors operate on raw voltage power (RUN_WITHOUT_ENCODER).
If you give it power, it just spins.
If a game element hits the wheel and slows it down, the motor doesn't care;
it just keeps supplying the same raw voltage.
When you switch the mode to RUN_USING_ENCODER, you tell the expansion hub:
 "Stop guessing. Use the encoder ticks to constantly measure our curre


2. PIDFCoefficients are the "Adjustment Rules"

Once the motor is actively listening to the encoder, it needs a math formula to
 decide how hard to push when the speed isn't perfect. That is what PIDFCoefficients(40, 0, 0, 12.5) does.
• The F (Feed-Forward = 12.5): This is the baseline guess. It tells the motor,
"To hit our target speed normally, you usually need roughly this much base voltage."
• The P (Proportional = 40): This is the muscle that fights back.
If a game element hits the launcher wheel and drops the speed below your threshold, the P value instantly notices the error and slams the gas pedal down to force the motor speed back up to your target velocity.

Summary

• Your Target Velocity is the Goal (Where you want to go).
• RUN_USING_ENCODER is the Speedometer (Checking if you are actually there).
• PIDFCoefficients is the Cruise Control System (Stepping on the gas or brake to keep you exactly on target).
     */



    /*
1. The Math Formula for F (12.5)

The F (Feed-Forward) value is a base guess of how much voltage the motor needs to hit a specific speed.
Instead of guessing randomly, engineers use a standard FTC SDK math formula to calculate it:

 F = 32767 / maximu ticks per second of teh motor (2621 ticks per second)

(Note: 32767 is a fixed number inside the FTC control hub's programming memory).
If you run a standard goBILDA launcher motor at 100% full power on a freshly charged battery,
its absolute top speed is roughly 2,621 ticks per second.

P(40) proportional: is the "muscle" that corrects errors when a game piece slows the wheel down.
You cannot calculate this with a simple formula; it has to be found through manual tuning:
• The engineers started testing with a very low P value (like 5 or 10).
• They fired a game element through the launcher. If the wheel slowed down and took too long to recover its speed, they increased P.
• They kept increasing the number until the wheel recovered almost instantly, stopping at 40 right before the motor started over-correcting,
 vibrating, or making a humming noise.

 D and I are 0 D is Derivative ( is the "muscle" that corrects errors when a game piece slows the wheel down.
  You cannot calculate this with a simple formula; it has to be found through manual tuning:
• The engineers started testing with a very low P value (like 5 or 10).
• They fired a game element through the launcher. If the wheel slowed down and
took too long to recover its speed, they increased P.
• They kept increasing the number until the wheel recovered almost instantly, stopping at
 40 right before the motor started over-correcting, vibrating, or making a humming noise.

I (Integral): This corrects tiny errors over long periods of time. Launchers require instant bursts of
power rather than long-term precision, so I is unnecessary and left at 0


More information :
• P is exactly right: When the launcher slows down after hitting a ball,
P calculates that error and immediately slams on the gas to give the motor its speed back.
• I is exactly right: If P gets stuck and can't quite get the motor all the way back to the target speed,
I watches the time and gives it that extra, continuous push until it reaches the goal.

• D is where we need a tiny tweak: D doesn't stop the robot from throwing more physical balls. Instead,
D acts as an electronic brake for the motor speed itself so the motor doesn't spin too fast.

The Tweak to "D"

Think of D as a stabilizer for the motor's speed.
If your motor is rushing to get back up to its target speed after a shot, it might gain speed so fast that it overshoots the target
(for example, flying past 1250 all the way up to 1350). If it spins too fast, your next ball will fly way too far!

• D is where we need a tiny tweak: D doesn't stop the robot from throwing more physical balls.
Instead, D acts as an electronic brake for the motor speed itself so the motor doesn't spin too fast.

The Tweak to "D"

Think of D as a stabilizer for the motor's speed.
If your motor is rushing to get back up to its target speed after a shot, it might gain speed so fast that it overshoots the target
(for example, flying past 1250 all the way up to 1350). If it spins too fast, your next ball will fly way too far!


1. The Motor (The Muscle) — Hardware

The physical goBILDA motor is completely "dumb." It doesn't know what PIDF is, and it doesn't know what speed it is spinning. It only knows how to turn its internal shafts when it receives raw electrical voltage from the battery.

2. The Encoder (The Eyes) — Hardware

The encoder is the physical sensor attached to the back of the motor. It sends raw electrical pulses (ticks) back to the Rev Control Hub every time the shaft turns.

3. The PIDF Algorithm (The Brain) — Software

This is where your code lives. When you type launcher.setPIDFCoefficients(...) into Android Studio or Blocks, you are sending those numbers to a dedicated microchip inside the Rev Control Hub.
• The Software inside that microchip constantly reads the incoming encoder pulses.
• The Software runs the PIDF math equations using your numbers (40, 0, 0, 12.5).


Scenario 1: Sucking a game piece IN (Forward)

You want to pull a game piece into the robot, so you slam down the Right Trigger all the way (1.0) and leave the Left Trigger alone (0.0).
• The Math: intakePower = 1.0 - 0.0;
• The Result: intakePower becomes 1.0 (Full speed forward). Your intake spins to suck the piece inside.

Scenario 2: Spitting a trapped piece OUT (Reverse)

A game piece gets jammed, or you accidentally sucked up the wrong item. You need to reverse the intake to spit it out. You leave the Right Trigger alone (0.0) and slam down the Left Trigger all the way (1.0).
• The Math: intakePower = 0.0 - 1.0;
• The Result: intakePower becomes -1.0 (Full speed backward). Your intake spins in reverse to spit the piece away.

Scenario 3: Going Slow (Proportional Control)

You don't want to spin full speed because it might damage something. You gently press the Right Trigger halfway down (0.4).
• The Math: intakePower = 0.4 - 0.0;
• The Result: intakePower becomes 0.4. The intake spins gently at only 40%



/*

1. You Press and Hold the Right Bumper

The very instant your finger pushes that button down, two things happen inside the robot:
• The Launcher Motor turns on and starts screaming to life, trying to reach full speed.
• The Feeder Servo (the thing that pushes the ball into the wheel) STAYS COMPLETELY STILL. It does not move yet. Why? Because the wheel is still spinning too slowly, and pushing a ball in right now would jam it.

2. You KEEP Holding the Right Bumper (A split-second later)

The launcher motor finishes ramping up. The computer chip checks the encoder ticks and says, "Okay, the wheel is spinning fast enough to make a good shot now!"
Because your finger is still holding the Right Bumper, the robot automatically triggers the feeder servo.
• The servo moves and pushes the ball into the fast-spinning wheel.
• BOOM! The ball shoots out of the robot.

3. The Wheel Slows Down (The automatic pause)

The instant the ball hits the wheel, it acts like a brake. The wheel slows down
     */



/*The intake mechanism and the launcher are two completely different physical parts of the robot, but they are connected inside the same storage hopper where the balls sit. [26]
Think of your robot like a vending machine:
• The Intake is the guy at the top loading the snacks into the machine.
• The Launcher is the spiral mechanism at the bottom dropping the snacks out.
• The Hopper is the glass cage in the middle holding all the snacks.
Here is exactly why the launcher needs to control the intake:

The Problem: Balls Get Wedged in the Hopper

When your intake sucks 3 or 4 balls into the robot, they all drop into the storage hopper together. They crowd around the entrance to the launcher wheel.
Because the balls are round and rubbery, they like to squeeze against each other and get wedged in a tight traffic jam. When you turn on your launcher, the wheel spins, but the balls are stuck in the hopper and refuse to roll forward into the wheel.

The Solution: Using the Intake as a Blender

To break up that traffic jam, the code uses a trick: it turns the intake rollers back on while you are shooting. [26]
Even though the intake's main job is to suck balls off the floor, its rollers are physically touching the balls inside the hopper. When the line intakePower += 0.5; runs, the intake rollers start spinning.
• This creates a massive amount of physical vibration.
• It churns the balls around like a blender.
• It shakes the traffic jam apart so the balls can freely drop down into the launcher wheel to be fired! [26]

Summary

The intake doesn't help the launcher spin faster, and it doesn't help the launcher throw further. The intake acts as a mechanical agitator. It shakes the balls loose inside the robot's belly so they don't get stuck.
Does it make sense now how the intake and launcher share the same storage area inside the robot?
If you want, we can move on to looking at how the drive chassis motors use their encoder ticks to move a specific distance!

*/


}


