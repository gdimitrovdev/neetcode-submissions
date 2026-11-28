private record ValueTimestamp(String value, int timestamp) { }

class TimeMap {

    private Map<String, List<ValueTimestamp>> map;

    public TimeMap() {
        this.map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!this.map.containsKey(key)) {
            List<ValueTimestamp> values = new ArrayList<>();
            values.add(new ValueTimestamp(value, timestamp));
            this.map.put(key, values);
            return;
        }

        List<ValueTimestamp> values = this.map.get(key);
        values.add(new ValueTimestamp(value, timestamp));
        this.map.put(key, values);
        return;
    }
    
    public String get(String key, int timestamp) {
        if (!this.map.containsKey(key)) {
            return "";
        }

        List<ValueTimestamp> values = this.map.get(key);
        int l = 0, r = values.size() - 1;

        while (l < r) {
            int mid = l + (r - l) / 2;
            
            if (values.get(mid).timestamp() > timestamp) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        if (l < values.size() && values.get(l).timestamp() <= timestamp) {
            return values.get(l).value();
        } else if (l > 0) {
            return values.get(l - 1).value();
        } else {
            return "";
        }
    }
}
