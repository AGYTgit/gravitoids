package gravitoids.entity.ship;

public class Scout extends Ship {




    private void applyDrag() {
    }

    private void brake() {
        if (this.isBraking()) {
        }
    }

    private void rotate() {
    }


    private void shoot() {
        if (this.isShooting()) {
            System.out.printf("shooting\n");
        }
    }
}
