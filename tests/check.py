"""Apoio aos testes em Python, sem depender de pytest."""

import sys
from pathlib import Path

# O LeetCode ja deixa esses modulos importados; aqui fazemos o mesmo.
LEETCODE_IMPORTS = """
import bisect, collections, functools, heapq, itertools, math, string
from collections import Counter, OrderedDict, defaultdict, deque
from typing import *
"""

_passed = 0
_failed = 0


def load_solution(test_file):
    """Carrega a classe Solution do solution.py que esta ao lado do teste."""
    path = Path(test_file).resolve().with_name("solution.py")
    if not path.exists():
        sys.exit(f"  crie o arquivo {path}")
    namespace = {"__name__": "solution"}
    exec(LEETCODE_IMPORTS, namespace)
    exec(compile(path.read_text(encoding="utf-8-sig"), str(path), "exec"), namespace)
    return namespace["Solution"]


def equal(name, expected, actual):
    global _passed, _failed
    if expected == actual:
        _passed += 1
        print(f"  ok    {name}")
    else:
        _failed += 1
        print(f"  FALHA {name}: esperado {expected}, veio {actual}")


def finish():
    """Chamar no fim do teste: sai com codigo 1 se algum caso falhou."""
    print(f"  {_passed} ok, {_failed} falha(s)")
    if _failed:
        sys.exit(1)
