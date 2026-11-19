package org.firstinspires.ftc.teamcode.actions;

import org.firstinspires.ftc.teamcode.RobotContext;

public abstract class Action {
    public boolean isStarted = false;
    public abstract void setContext(RobotContext robotContext);
    public abstract void start();
    public abstract void update();
    public abstract void stop();
    public abstract boolean isFinished();
    public abstract boolean isFailed();
    public abstract void doIfFailed();
}
