
import yaml
from pathlib import Path

class Config:

    BASE_DIR = Path(__file__).resolve().parent

    # Read YAML configuration
    with open(BASE_DIR / "configation.yml", "r") as file:
        DATA = yaml.safe_load(file)

    # Inherit file paths from YAML
    DATA_STORE = BASE_DIR / DATA["data_store"]

    DATA_PREDICTION = BASE_DIR / DATA["data_prediction"]

    HOUSE_RENT_FILE = BASE_DIR / DATA["house_rent_file"]

    OWNER_FILE = BASE_DIR / DATA["owner_file"]
