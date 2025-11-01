import os
import sys
import subprocess
from pathlib import Path

def run_test(test_file):
    name = os.path.basename(test_file)
    print(f"\nRunning test: {name}")
    
    # Run the test and capture output
    result = subprocess.run(['java', '-cp', 'bin;antlr-4.13.2-complete.jar', 'simplf.Simplf', test_file], 
                          capture_output=True, text=True)
    
    # Get expected output file path
    expected_file = test_file.replace('.simplf', '_out')
    
    try:
        with open(expected_file, 'r') as f:
            expected = f.read().strip()
            actual = result.stdout.strip()
            
            if expected == actual:
                print(f"✓ {name} PASSED")
                return True
            else:
                print(f"✗ {name} FAILED")
                print("\nExpected output:")
                print(expected)
                print("\nActual output:")
                print(actual)
                return False
                
    except FileNotFoundError:
        print(f"Could not find expected output file: {expected_file}")
        return False

def main():
    # Get all test files
    test_dir = Path('tests')
    test_files = list(test_dir.glob('*.simplf'))
    
    if not test_files:
        print("No test files found in tests/ directory")
        return
    
    total = len(test_files)
    passed = 0
    
    # Run each test
    for test_file in test_files:
        if run_test(str(test_file)):
            passed += 1
    
    # Print summary
    print(f"\nTest Summary: {passed}/{total} tests passed")

if __name__ == "__main__":
    main()