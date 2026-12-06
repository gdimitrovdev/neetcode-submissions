#include <list>
#include <unordered_map>
#include <utility>

class LRUCache {
private:
    using ListType = std::list<std::pair<int, int>>;
    using MapType = std::unordered_map<int, ListType::iterator>;

    ListType lru;
    MapType lookup;
    int capacity = 0;

    void move_mru(ListType::iterator listIt) {
        lru.splice(lru.end(), lru, listIt);
    }

public:
    LRUCache(int capacity) {
        this->capacity = capacity;
    }

    int get(int key) {
        if (!lookup.contains(key)) {
            return -1;
        }

        ListType::iterator listIt = lookup[key];
        move_mru(listIt);
        return listIt->second;
    }

    void put(int key, int value) {
        if (capacity <= 0) {
            return;
        }

        if (lookup.contains(key)) {
            ListType::iterator listIt = lookup[key];
            listIt->second = value;
            move_mru(listIt);
            return;
        }

        if (static_cast<int>(lru.size()) == capacity) {
            int lruKey = lru.front().first;
            lookup.erase(lruKey);
            lru.pop_front();
        }

        lru.push_back({key, value});
        lookup[key] = std::prev(lru.end());
    }
};