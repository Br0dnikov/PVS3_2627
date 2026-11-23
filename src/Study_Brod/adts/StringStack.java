package Study_Brod.adts;

public class StringStack implements MyStack{
    String[] data;
    int freeIndex;

    StringStack(){
        data = new String[5];
        freeIndex = 0;
    }

    private void expandArray(){
        String[] newArray = new String[(int)(data.length*1.5)];

        for (int i = 0; i < data.length; i++) {
            newArray[i] =data[i];
        }
        data =newArray;
    }

    @Override
    public void push(String toAdd){
        if (freeIndex== data.length){
            expandArray();
        }
        data[freeIndex] = toAdd;
        freeIndex++;
    }

    @Override
    public String pop(){
        if(isEmpty()){
            return null;
        }
        else {
            freeIndex--;
            return data[freeIndex-1];
        }

    }

    @Override
    public String peek(){
        if (isEmpty()){
            return null;
        }
        else{
            return data[freeIndex-1];
        }
    }

    @Override
    public boolean isEmpty(){
        return (freeIndex == 0);
    }

    static void main(String[] args) {
        StringStack test = new StringStack();
        test.push("test");
        test.push("hello");
        System.out.println(test.pop());
        test.push("world");
        System.out.println(test.pop());
        System.out.println(test.peek());
    }
}
