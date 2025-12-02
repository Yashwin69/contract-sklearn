import json
import pandas as pd
import sys

INPUT = 'CUAD_v1.json'  # place the CUAD JSON here before running

try:
    with open(INPUT, 'r', encoding='utf-8') as f:
        data = json.load(f)
except FileNotFoundError:
    print(f'ERROR: {INPUT} not found. Download CUAD and place file at python-ml-server\\{INPUT}')
    sys.exit(1)

texts = []
labels = []

for item in data.get('data', []):
    for paragraph in item.get('paragraphs', []):
        for qa in paragraph.get('qas', []):
            clause_type = qa.get('question')
            for ans in qa.get('answers', []):
                snippet = ans.get('text', '').strip()
                if snippet:
                    texts.append(snippet)
                    labels.append(clause_type)

df = pd.DataFrame({'text': texts, 'label': labels})
df.to_csv('cuad_sklearn.csv', index=False)
print('Saved cuad_sklearn.csv with', len(df), 'rows.')
