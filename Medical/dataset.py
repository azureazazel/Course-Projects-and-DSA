import wfdb
import numpy as np
import pandas as pd
import os

# Define dataset location on PhysioNet
database = 'mitdb'  # MIT-BIH Arrhythmia Database
record_list = wfdb.get_record_list(database)  # Get all available recordings

# Create a directory to store downloaded files
if not os.path.exists("MIT-BIH"):
    os.mkdir("MIT-BIH")

# Download the dataset
for record in record_list:
    wfdb.dl_database(database, dl_dir="MIT-BIH", records=[record])
    print(f"Downloaded {record}")

print("MIT-BIH Dataset Downloaded Successfully!")
