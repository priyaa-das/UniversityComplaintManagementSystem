
from flask import Flask, request, jsonify
import joblib
import re
import os

app = Flask(__name__)

# Load trained ML model and TF-IDF vectorizer
BASE_DIR = os.path.dirname(os.path.abspath(__file__))
MODEL_DIR = os.path.join(BASE_DIR, '..', 'complaint_ml')

model = joblib.load(os.path.join(MODEL_DIR, 'complaint_model.pkl'))
tfidf = joblib.load(os.path.join(MODEL_DIR, 'tfidf_vectorizer.pkl'))

# Clean complaint text
def clean_text(text):
    text = str(text).lower()
    text = re.sub(r'[^a-z\s]', ' ', text)
    text = re.sub(r'\s+', ' ', text)
    return text.strip()

# Home route
@app.route('/')
def home():
    return "University Complaint ML Service is Running!"

# Prediction route
@app.route('/predict', methods=['POST'])
def predict():
    data = request.get_json()

    if not data or not data.get('complaint'):
        return jsonify({'error': 'Complaint text is required'}), 400

    complaint = clean_text(data['complaint'])
    features = tfidf.transform([complaint])
    prediction = model.predict(features)[0]

    return jsonify({
        'predicted_category': prediction
    })

if __name__ == '__main__':
    app.run(host='127.0.0.1', port=5000, debug=False)
