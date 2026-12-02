// addNum : log(n), getIntervals : k
// k -> no. intervals
class SummaryRanges {
    TreeMap<Integer, Interval> tree;

    public SummaryRanges() {
        tree = new TreeMap<>();
    }

    public void addNum(int val) {
        Integer leftStart = tree.floorKey(val);
        Integer rightStart = tree.ceilingKey(val);

        // Case 1: Already inside an interval
        if (leftStart != null && tree.get(leftStart).end >= val) {
            return;
        }

        boolean connectsLeft = leftStart != null
                && tree.get(leftStart).end + 1 == val;

        boolean connectsRight = rightStart != null
                && rightStart == val + 1;

        if (connectsLeft && connectsRight) {
            Interval left = tree.get(leftStart);
            Interval right = tree.get(rightStart);

            left.end = right.end;
            tree.remove(rightStart);

        } else if (connectsLeft) {
            tree.get(leftStart).end = val;

        } else if (connectsRight) {
            Interval right = tree.get(rightStart);

            tree.remove(rightStart);
            tree.put(val, new Interval(val, right.end));

        } else {
            tree.put(val, new Interval(val, val));
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[tree.size()][2];

        int i = 0;
        for (Interval interval : tree.values()) {
            res[i][0] = interval.start;
            res[i][1] = interval.end;
            i++;
        }

        return res;
    }

    static class Interval {
        int start;
        int end;
        Interval(int s, int e) {
            start = s;
            end = e;
        }
    }
}

// addNum : log(n), getIntervals : n
class SummaryRanges {
    TreeSet<Integer> set;

    public SummaryRanges() {
        set = new TreeSet<>();
    }

    public void addNum(int value) {
        set.add(value);
    }

    public int[][] getIntervals() {
        List<int[]> res = new ArrayList<>();
        for (int val : set) {
            if (!res.isEmpty() && res.get(res.size() - 1)[1] == val - 1) {
                res.get(res.size() - 1)[1] = val;
            } else {
                res.add(new int[]{val, val});
            }
        }

        return res.toArray(new int[0][0]);
    }
}