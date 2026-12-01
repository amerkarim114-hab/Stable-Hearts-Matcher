#!/bin/bash
cd "$(dirname "$0")"
python3 algo.py > /tmp/o_py.txt
g++ -O2 algo.cpp -o /tmp/algo_cpp && /tmp/algo_cpp > /tmp/o_cpp.txt
go run algo.go > /tmp/o_go.txt
mkdir -p /tmp/jv && cp Algo.java /tmp/jv/Main.java && java /tmp/jv/Main.java > /tmp/o_java.txt
node algo.js > /tmp/o_js.txt
cat /tmp/o_py.txt; r=0
for f in cpp go java js; do if cmp -s /tmp/o_py.txt /tmp/o_$f.txt; then echo "$f OK"; else echo "$f DIFFERENT"; r=1; fi; done
exit $r
