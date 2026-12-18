package designpatterns;

/**
 * Finite State Machine enforcing valid e-commerce order lifecycle transitions.
 */
public class OrderStateMachine {

    public enum Status { NEW, PAID, SHIPPED, DELIVERED, CANCELLED }

    private Status status = Status.NEW;

    public Status getStatus() {
        return status;
    }

    public void pay() {
        if (status != Status.NEW) {
            throw new IllegalStateException("Can only pay a NEW order (current: " + status + ").");
        }
        status = Status.PAID;
    }

    public void ship() {
        if (status != Status.PAID) {
            throw new IllegalStateException("Can only ship a PAID order (current: " + status + ").");
        }
        status = Status.SHIPPED;
    }

    public void deliver() {
        if (status != Status.SHIPPED) {
            throw new IllegalStateException("Can only deliver a SHIPPED order (current: " + status + ").");
        }
        status = Status.DELIVERED;
    }

    public void cancel() {
        if (status == Status.SHIPPED || status == Status.DELIVERED || status == Status.CANCELLED) {
            throw new IllegalStateException("Cannot cancel order in state: " + status);
        }
        status = Status.CANCELLED;
    }

    public static void main(String[] args) {
        OrderStateMachine order = new OrderStateMachine();
        order.pay();
        order.ship();
        order.deliver();
        System.out.println("Final order status: " + order.getStatus());
    }
}
