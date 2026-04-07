package Elevator;

import java.util.LinkedList;
import java.util.Queue;

public class Elevator {
    private int currentFloor;
    private Direction direction;
    private Queue<Request> requests;

    public Elevator(){
        currentFloor=0;
        direction=Direction.IDLE;
        requests=new LinkedList<>();
    }

    public void addRequest(Request request){
        requests.offer(request);
    }

    public void move(){
        if(requests.isEmpty()){
            direction=Direction.IDLE;
            System.out.println("Elevator is Idle");
            return;
        }
        Request request=requests.peek();
        int targetFloor=request.getFloor();

        if(currentFloor<targetFloor){
            direction=Direction.UP;
            currentFloor++;
        }
        else if(currentFloor>targetFloor){
            direction=Direction.DOWN;
            currentFloor--;
        }
        else{
            System.out.println("Reached floor: " + currentFloor);
            requests.poll();
        }
        System.out.println("Current Floor: "+currentFloor+" Direction: "+direction);
    }

    public boolean hasRequest(){
        return !requests.isEmpty();
    }

}
