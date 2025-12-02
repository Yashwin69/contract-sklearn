import pandas as pd
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.svm import LinearSVC
from sklearn.calibration import CalibratedClassifierCV
from sklearn.pipeline import Pipeline
from sklearn.model_selection import train_test_split
from sklearn.metrics import classification_report, accuracy_score
import joblib
import sys

CSV = 'cuad_sklearn.csv'
MODEL_OUT = 'cuad_sklearn_model.pkl'

try:
    df = pd.read_csv(CSV)
except FileNotFoundError:
    print(f'ERROR: {CSV} not found. Run prepare_cuad_sklearn.py first.')
    sys.exit(1)

X = df['text'].astype(str)
y = df['label'].astype(str)

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42, stratify=y
)

pipeline = Pipeline([
    ('tfidf', TfidfVectorizer(stop_words='english', max_features=50000, ngram_range=(1,2))),
    ('clf', CalibratedClassifierCV(LinearSVC(), cv=3))
])

print('Training model...')
pipeline.fit(X_train, y_train)

print('Evaluating...')
preds = pipeline.predict(X_test)
print("Accuracy:", accuracy_score(y_test, preds))
print(classification_report(y_test, preds))

joblib.dump(pipeline, MODEL_OUT)
print("Saved model ->", MODEL_OUT)

