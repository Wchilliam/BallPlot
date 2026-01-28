
import edu.wpi.first.math.geometry.Translation2d;

public class BallPlotUtil {
    
    public static Translation3d getBallPosition(
        Translation3d exitPosition,
        ChassisSpeeds chassisSpeeds,
        double exitVelocity,
        double exitPercent,
        double hoodAngleRad,
        Translation2d shooterOffset,
        double timeSeconds
    ) {

        double robotVelocityX = chassisSpeeds.vxMetersPerSecond;
        double robotVelocityY = chassisSpeeds.vyMetersPerSecond;

        double effectiveExitVelocity = exitVelocity * exitPercent;

        double exitVelocityX = effectiveExitVelocity * Math.cos(hoodAngleRad);
        double exitVelocityZ = effectiveExitVelocity * Math.sin(hoodAngleRad);

        double omega = chassisSpeeds.omegaRadiansPerSecond;

        double vRotX = -omega * shooterOffset.getY();
        double vRotY = omega * shooterOffset.getX();

        double initialVelocityX = exitVelocityX + robotVelocityX + vRotX;
        double initialVelocityY = robotVelocityY + vRotY;
        double initialVelocityZ = exitVelocityZ;

        double x = exitPosition.getX() + initialVelocityX * timeSeconds;
        double y = exitPosition.getY() + initialVelocityY * timeSeconds;
        double z = exitPosition.getZ() + initialVelocityZ * timeSeconds - 0.5 * 9.81 * timeSeconds * timeSeconds;


        return new Translation3d(x,y,z);
    }
}