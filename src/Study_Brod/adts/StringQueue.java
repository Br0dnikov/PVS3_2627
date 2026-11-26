package Study_Brod.adts;

public class StringQueue {
    QueueLink first;
    QueueLink last;

    void enqueue(String toAdd){
        QueueLink link = new QueueLink();
        link.data = toAdd;

        if (first == null){
            first = link;
            last = link;
        }
        else {
            last.next = link;
            last = link;
        }
    }

    String dequeue(){
        if (first == null){
            return null;
        }

        String toReturn = first.data;
        first = first.next;
        return toReturn;
    }

    String peek(){
        return first.data;
    }

    int getSize() {
        int sizeCounter = 1;
        QueueLink helper = first;
        if (helper == null) {
            return 0;
        }
        while (helper.next != null) {
            sizeCounter++;
            helper = helper.next;
        }
        return sizeCounter;
    }

}
class  QueueLink{
    String data;
    QueueLink next;
}
