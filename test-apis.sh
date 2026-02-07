#!/bin/bash

echo "================================"
echo "Testing TabligBD API Endpoints"
echo "================================"
echo ""

BASE_URL="http://localhost:8099/api/v1"

# Test 1: Search Posts without keyword (should return all public posts)
echo "1. Testing Post Search API - No keyword"
curl -s "${BASE_URL}/posts/search" | head -50
echo ""
echo "---"
echo ""

# Test 2: Search Posts with simple keyword
echo "2. Testing Post Search API - keyword='মাশা'"
curl -s -G "${BASE_URL}/posts/search" --data-urlencode "keyword=মাশা" | head -50
echo ""
echo "---"
echo ""

# Test 3: Search Posts with another keyword
echo "3. Testing Post Search API - keyword='রহিম'"
curl -s -G "${BASE_URL}/posts/search" --data-urlencode "keyword=রহিম" | head -50
echo ""
echo "---"
echo ""

# Test 4: Search Posts with pagination
echo "4. Testing Post Search API - keyword='তাবলিগ' with pagination"
curl -s -G "${BASE_URL}/posts/search" --data-urlencode "keyword=তাবলিগ" --data-urlencode "page=0" --data-urlencode "size=5" | head -50
echo ""
echo "---"
echo ""

# Test 5: Get all Varsities
echo "5. Testing Varsities API"
curl -s "${BASE_URL}/varsities?page=0&size=2" | head -30
echo ""
echo "---"
echo ""

# Test 6: Get all Takajas
echo "6. Testing Takajas API"
curl -s "${BASE_URL}/takajas?page=0&size=2" | head -30
echo ""
echo "================================"
