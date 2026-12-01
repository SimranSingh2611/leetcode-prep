/*
 * Interview quick notes — primary solution:
 * Talking points:
 * - I'd append each key's writes to a chronological list.
 * - A query searches for the last timestamp no greater than the requested time; no qualifying
 *   timestamp returns an empty string.
 * Time complexity: For m writes to a key: expected amortized O(1) per set, O(log(m + 1)) per
 *   get. The TreeMap alternative uses O(log(m + 1)) for both.
 * Space complexity: O(W + C) persistent storage for W entries and C stored string characters;
 *   O(1) search state.
 */

// 981. Time Based Key-Value Store
// https://leetcode.com/problems/time-based-key-value-store/
// NeetCode 150: https://neetcode.io/problems/time-based-key-value-store/question?list=neetcode150
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

// LeetCode's required class. Expected amortized O(1) set, O(log(m + 1)) get.
/*
 * TYPE (get): MAXIMIZATION -- latest history index with timestamp <= query.
 * BOUNDS: lo=-1 (virtual true), hi=m (virtual false); return value at lo or "".
 */
class TimeMap {

    Map<String, List<String>> keyToValues;
    Map<String, List<Integer>> keyToTimestamp;

    public TimeMap() {
        keyToValues = new HashMap<>();
        keyToTimestamp = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        keyToValues.putIfAbsent(key, new ArrayList<>());
        keyToValues.get(key).add(value);
        
        keyToTimestamp.putIfAbsent(key, new ArrayList<>());
        keyToTimestamp.get(key).add(timestamp);
    }
    
    public String get(String key, int timestamp) {
        List<Integer> list = keyToTimestamp.get(key);
        if (list == null) {
            return "";
        }
        // maximization
        int lo = -1;          // Virtual true endpoint.
        int hi = list.size(); // Virtual false endpoint.

        while (lo + 1 < hi) {
            int mid = lo + (hi - lo) / 2;

            if (list.get(mid) <= timestamp) {
                lo = mid; // Qualifies; look for a later qualifying write.
            } else {
                hi = mid; // Too late.
            }
        }

        return lo == -1 ? "" : keyToValues.get(key).get(lo);
    }
}