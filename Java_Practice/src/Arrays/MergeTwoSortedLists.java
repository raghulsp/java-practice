package Arrays;

import java.util.List;

public class MergeTwoSortedLists {

    static class ListNode{
        int value;
        ListNode next;

        ListNode(int value){
            this.value = value;
        }

    }

    public static void main(String[] args){
        ListNode firstListHead = new ListNode(1);
        firstListHead.next = new ListNode(3);
        firstListHead.next.next = new ListNode(5);

        ListNode secondListHead = new ListNode(2);
        secondListHead.next = new ListNode(4);
        secondListHead.next.next = new ListNode(6);

        ListNode mergedHead = merge(firstListHead, secondListHead);

        ListNode walker = mergedHead;
        while(walker != null){
            System.out.println(walker.value + " ");
            walker = walker.next;
        }


    }

    public static ListNode merge(ListNode firstListHead, ListNode secondListHead){
        ListNode dummyHead = new ListNode(0);

        ListNode tail = dummyHead;

        ListNode firstWalker = firstListHead;
        ListNode secondWalker = secondListHead;

        while(firstWalker != null && secondWalker != null){
            int firstValue = firstWalker.value;
            int secondValue = secondWalker.value;

            boolean takeFromFirstList = firstValue <= secondValue;

            if(takeFromFirstList){
                tail.next = firstWalker;
                firstWalker = firstWalker.next;
            }
            else {
                tail.next = secondWalker;
                secondWalker = secondWalker.next;
            }

            tail = tail.next;
        }

        boolean firstListHasLeftOver = firstWalker != null;

        if(firstListHasLeftOver){
            tail.next = firstWalker;
        }
        else{
            tail.next = secondWalker;
        }

        return dummyHead.next;

    }

}
