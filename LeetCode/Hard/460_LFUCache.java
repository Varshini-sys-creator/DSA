/**
 * Problem Link : https://leetcode.com/problems/lfu-cache/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class LFUCache {
    class Node{
        int key,value,fre;
        Node pre,next;

        Node(int key,int value){
            this.key=key;
            this.value=value;
            fre=1;
        }
    }
    class DLL{
        Node head,tail;
        int size;

        DLL(){
            head=new Node(0,0);
            tail=new Node(0,0);
            head.next=tail;
            tail.pre=head;
            size=0;
        }

        void add(Node node){
            tail.pre.next=node;
            node.pre=tail.pre;
            node.next=tail;
            tail.pre=node;
            size++;
        }

        void remove(Node node){
            node.pre.next=node.next;
            node.next.pre=node.pre;
            size--;
        }

        Node removeLRU(){
            if(size==0)  
              return null;
             Node lru=head.next;
             remove(lru);
             return lru;

        }
    }

    int capacity;
    int minfre;
    HashMap<Integer,Node>keymap=new HashMap<>();
    HashMap<Integer,DLL>fremap=new HashMap<>();


    public LFUCache(int capacity) {
        this.capacity=capacity;
        this.minfre=0;
    }

    private void update(Node node){
        int oldfre=node.fre;
        DLL oldlist=fremap.get(oldfre);
        oldlist.remove(node);

        if(oldlist.size==0){
            fremap.remove(oldfre);
            if(minfre==oldfre)
              minfre++;
        }
    
    node.fre++;
    fremap.putIfAbsent(node.fre,new DLL());
    fremap.get(node.fre).add(node);
    }
    
    public int get(int key) {
        if(!keymap.containsKey(key))
           return -1;
        
        Node node=keymap.get(key);
        update(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(capacity==0)
          return ;
        if(keymap.containsKey(key)){
            Node node=keymap.get(key);
            node.value=value;
            update(node);
            return;
        }
        if(keymap.size()==capacity){
             DLL list=fremap.get(minfre);
             Node lru=list.removeLRU();
             keymap.remove(lru.key);
             if(list.size==0)
              fremap.remove(minfre);
        }
        Node nn=new Node(key,value);
        keymap.put(key,nn);
        fremap.putIfAbsent(1,new DLL());
        fremap.get(1).add(nn);
        minfre=1;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
