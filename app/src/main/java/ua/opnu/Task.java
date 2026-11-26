package ua.opnu;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Task {
    public static void main(String[] args) {

    }

    public void removeShorterStrings(List<String> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).length() <= list.get(i + 1).length()) {
                list.remove(i);
            } else {
                list.remove(i + 1);
            }
        }
    }

    public void stutter(List<String> list) {
        for (int i = 0; i < list.size(); i += 2) {
            list.add(i + 1, list.get(i));
        }
    }

    public void switchPairs(List<String> list) {
        for (int i = 0; i < list.size() - 1; i += 2) {
            String temp = list.get(i);
            list.set(i, list.get(i + 1));
            list.set(i + 1, temp);
        }
    }

    public void removeDuplicates(List<String> list) {
        int i = 0;

        while (i < list.size() - 1) {
            if (list.get(i).equals(list.get(i + 1))) {
                list.remove(i + 1);
            } else {
                i++;
            }
        }
    }

    public void markLength4(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).length() == 4) {
                list.add(i, "****");
                i++;
            }
        }
    }

    public boolean isPalindrome(Queue<Integer> queue) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (Integer number : queue) {
            stack.push(number);
        }

        for (Integer number : queue) {
            if (!number.equals(stack.pop())) {
                return false;
            }
        }

        return true;
    }

    public void reorder(Queue<Integer> queue) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int size = queue.size();

        for (int i = 0; i < size; i++) {
            int number = queue.remove();

            if (number < 0) {
                stack.push(number);
            } else {
                queue.add(number);
            }
        }

        int count = queue.size();

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        for (int i = 0; i < count; i++) {
            queue.add(queue.remove());
        }
    }

    public void rearrange(Queue<Integer> queue) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int size = queue.size();

        for (int i = 0; i < size; i++) {
            int number = queue.remove();

            if (number % 2 == 0) {
                queue.add(number);
            } else {
                stack.push(number);
            }
        }

        int count = queue.size();

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        for (int i = 0; i < count; i++) {
            queue.add(queue.remove());
        }

        for (int i = 0; i < size - count; i++) {
            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }

    public int maxLength(Set<String> set) {
        int max = 0;

        for (String str : set) {
            if (str.length() > max) {
                max = str.length();
            }
        }

        return max;
    }

    public void removeEvenLength(Set<String> set) {
        Iterator<String> iterator = set.iterator();

        while (iterator.hasNext()) {
            String str = iterator.next();

            if (str.length() % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public int numInCommon(List<Integer> list1, List<Integer> list2) {
        Set<Integer> common = new HashSet<>();

        for (Integer number : list1) {
            if (list2.contains(number)) {
                common.add(number);
            }
        }

        return common.size();
    }

    public boolean isUnique(Map<String, String> map) {
        Set<String> values = new HashSet<>();

        for (String value : map.values()) {
            if (values.contains(value)) {
                return false;
            }

            values.add(value);
        }

        return true;
    }

    public Map<String, Integer> intersect(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new HashMap<>();

        for (String key : map1.keySet()) {
            if (map2.containsKey(key)
                    && map1.get(key).equals(map2.get(key))) {
                result.put(key, map1.get(key));
            }
        }

        return result;
    }

    public Map<String, Integer> reverse(Map<Integer, String> map) {
        Map<String, Integer> result = new HashMap<>();

        for (Integer key : map.keySet()) {
            result.put(map.get(key), key);
        }

        return result;
    }

    public int rarest(Map<String, Integer> map) {
        Map<Integer, Integer> counts = new HashMap<>();

        for (Integer value : map.values()) {
            if (counts.containsKey(value)) {
                counts.put(value, counts.get(value) + 1);
            } else {
                counts.put(value, 1);
            }
        }

        int minCount = Integer.MAX_VALUE;
        int result = 0;

        for (Integer value : counts.keySet()) {
            int count = counts.get(value);

            if (count < minCount
                    || (count == minCount && value < result)) {
                minCount = count;
                result = value;
            }
        }

        return result;
    }

    public int maxOccurrences(List<Integer> list) {
        Map<Integer, Integer> counts = new HashMap<>();

        for (Integer number : list) {
            if (counts.containsKey(number)) {
                counts.put(number, counts.get(number) + 1);
            } else {
                counts.put(number, 1);
            }
        }

        int max = 0;

        for (Integer count : counts.values()) {
            if (count > max) {
                max = count;
            }
        }

        return max;
    }

}