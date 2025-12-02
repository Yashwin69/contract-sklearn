from fastapi import FastAPI
from pydantic import BaseModel
import joblib
import os

MODEL_PATH = "cuad_sklearn_model.pkl"

app = FastAPI(title="CUAD Improved SVM Server")

if os.path.exists(MODEL_PATH):
    model = joblib.load(MODEL_PATH)
else:
    model = None
    print("⚠ Model missing. Train first!")

class ContractInput(BaseModel):
    text: str

@app.post("/analyze_ml")
def analyze_ml(data: ContractInput):
    if model is None:
        return {"error": "Model not found. Train first."}

    text = data.text

    probs = model.predict_proba([text])[0]
    labels = model.classes_

    top_idx = probs.argmax()
    top_label = labels[top_idx]
    top_prob = float(probs[top_idx])

    low_risk = ["Confidentiality", "Payment Terms"]
    base_risk = 20 if top_label in low_risk else 60
    risk_score = min(100, int(base_risk + (1 - top_prob) * 40))

    return {
        "clause_detected": top_label,
        "confidence": top_prob,
        "risk_score": risk_score,
        "all_scores": {str(label): float(prob) for label, prob in zip(labels, probs)}
    }
