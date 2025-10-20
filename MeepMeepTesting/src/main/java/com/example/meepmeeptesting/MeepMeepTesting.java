package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.core.colorscheme.scheme.ColorSchemeBlueDark;
import com.noahbres.meepmeep.core.colorscheme.scheme.ColorSchemeRedDark;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

enum Route
{
    ROBOT_1,
    ROBOT_2
}

public class MeepMeepTesting {
    public static final double MAX_VEL = 80;
    public static final double MAX_ACCEL = 60;
    public static final double MAX_ANG_VEL = Math.toRadians(180);
    public static final double MAX_ANG_ACCEL = Math.toRadians(180);
    public static final double TRACK_WIDTH = 15;
    public static final Route ROUTE = Route.ROBOT_2;
    public static final double DELAY = 5;

    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setColorScheme(new ColorSchemeRedDark())
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

//        RoadRunnerBotEntity mySecondBot = new DefaultBotBuilder(meepMeep)
//                // We set this bot to be red
//                .setColorScheme(new ColorSchemeBlueDark())
//                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
//                .build();

        switch (ROUTE)
        {
            case ROBOT_1:
                myBot = robot1(meepMeep);
                break;
            case ROBOT_2:
                myBot = robot2(meepMeep);
                break;

        }

//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-24, 24, Math.toRadians(135)))
//                .strafeToConstantHeading(new Vector2d(-10, 10))
//                .waitSeconds(3) // shoot
//                .turn(Math.toRadians(-45)) // face a3 artifacts
////                .splineTo(new Vector2d(-11.5, 41), Math.toRadians(90))
//                .strafeToConstantHeading(new Vector2d(-11.5, 46)) //
//                .strafeToConstantHeading(new Vector2d(-10, 10))
////                .strafeToConstantHeading(new Vector2d(-11.5, 50))
//                .turn(Math.toRadians(45)) // face goal
//                .waitSeconds(3)
//                .turn(Math.toRadians(-45))
////                .turn(Math.toRadians(-150))
//                .strafeToConstantHeading(new Vector2d(-6, 53))
//                .strafeToConstantHeading(new Vector2d(11.5, 31))
////                .turn(Math.toRadians(-90))
////                .splineTo(new Vector2d(10, 47), Math.toRadians(-90))
//                .strafeToConstantHeading(new Vector2d(10, 47))
//                .turn(Math.toRadians(135)) //face shooting triangle
////                .strafeToConstantHeading(new Vector2d(11.5, 40))
//                .splineTo(new Vector2d(-35, 35), Math.toRadians(135))
//                .build());
//
//        mySecondBot.runAction(mySecondBot.getDrive().actionBuilder(new Pose2d(54, 16, Math.toRadians(160)))
////                .strafeToConstantHeading(new Vector2d(-30, 30))
////                .waitSeconds(3)
////                .turn(Math.toRadians(45))
////                .waitSeconds(2)
//                .waitSeconds(3)
//                .strafeToConstantHeading(new Vector2d(55, 56))
//                .waitSeconds(1)
//                .strafeToConstantHeading(new Vector2d(54, 16))
//                .waitSeconds(3)
//                .turn(Math.toRadians(-20))
//                .splineTo(new Vector2d(35, 50), Math.toRadians(90))
//                .turn(Math.toRadians(70))
//                .strafeToConstantHeading(new Vector2d(54, 16))
////                .splineTo(new Vector2d(58, 12), Math.toRadians(135))
//                .build());


        meepMeep.setBackground(MeepMeep.Background.FIELD_DECODE_OFFICIAL)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f) // field opacity
                .addEntity(myBot) // add robot
//                .addEntity(mySecondBot)
                .start();
    }

    private static RoadRunnerBotEntity robot1(MeepMeep meepMeep)
    {
        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setColorScheme(new ColorSchemeRedDark())
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-49, 48, Math.toRadians(135)))
                .strafeToConstantHeading(new Vector2d(-10, 10))
                .waitSeconds(3) // shoot
                .turn(Math.toRadians(-45)) // face a3 artifacts
//                .splineTo(new Vector2d(-11.5, 41), Math.toRadians(90))
                .strafeToConstantHeading(new Vector2d(-11.5, 46)) //
                .strafeToConstantHeading(new Vector2d(-10, 10))
//                .strafeToConstantHeading(new Vector2d(-11.5, 50))
                .turn(Math.toRadians(45)) // face goal
                .waitSeconds(3)
                .turn(Math.toRadians(-45))
//                .turn(Math.toRadians(-150))
                .strafeToConstantHeading(new Vector2d(-6, 53))
                .strafeToConstantHeading(new Vector2d(11.5, 31))
//                .turn(Math.toRadians(-90))
//                .splineTo(new Vector2d(10, 47), Math.toRadians(-90))
                .strafeToConstantHeading(new Vector2d(10, 47))
                .turn(Math.toRadians(135)) //face shooting triangle
//                .strafeToConstantHeading(new Vector2d(11.5, 40))
                .splineTo(new Vector2d(-35, 35), Math.toRadians(135))
                .build());

        return myBot;
    }

    private static RoadRunnerBotEntity robot2(MeepMeep meepMeep)
    {
        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // We set this bot to be red
                .setColorScheme(new ColorSchemeBlueDark())
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(54, 16, Math.toRadians(160)))
                .waitSeconds(3)
                .strafeToConstantHeading(new Vector2d(55, 56))
                .waitSeconds(1)
                .strafeToConstantHeading(new Vector2d(54, 16))
                .waitSeconds(3)
                .turn(Math.toRadians(-20))
                .splineTo(new Vector2d(35, 50), Math.toRadians(90))
                .turn(Math.toRadians(70))
                .strafeToConstantHeading(new Vector2d(54, 16))
//                .splineTo(new Vector2d(58, 12), Math.toRadians(135))
                .build());

        return myBot;
    }
}