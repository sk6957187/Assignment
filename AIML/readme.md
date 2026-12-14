Install Streamlit software --> **pip install streamlit** (This download is one time process for each system)

Create new project --> create new folder and inside folder create new file **app.py**

Run project --> **streamlit run app.py** (run on default port **8501**)  
            --> **streamlit run app.py --server.address 0.0.0.0 --server.port 4040**

*Required software is*:-
python, pip, streamlit 
python -m pip install PyYAML
python -m pip install matplotlib
python -m pip install numpy



## HTML vs Streamlit comparison  
| HTML element | Purpose | Streamlit equivalent |  
|---|---|---|   
| `<div>` |	Container / block | `st.container()`|
|`<span>` | Inline text | `st.markdown()` |   
| `<h1>` | Main heading	| `st.title()` |
| `<h2>` | Heading | `st.header()` |
| `<h3>` | Subheading | `st.subheader()` |
| `<h6>` | Subheading | `st.markdown("<h6>Text</h6>", unsafe_allow_html=True)` |
| `<p>` | Paragraph | `st.write()` / `st.text()` |
| `<textarea>` | Multi-line input | `st.text_area()` |
| `<input>` | Input field | `st.text_input()` |
| `<button>` | Button | `st.button()` |
| `<header>` | Page header | `st.header()` / `st.container()` |
| `<footer>` | Page footer | `st.markdown()` |
| `<img>` | Image | `st.image()` |
| `<a>` | Hyperlink | `st.link_button()` |
| `<form>` | Form | `st.form()` |
| `<select>` | Dropdown | `st.selectbox()` |
| `<ul>`, `<li>` | List | `st.markdown()` |
| `<table>` | Table | `st.table()` / `st.dataframe()` |
| `<br>` | Line break | `st.markdown()` |
| `<hr>` | Horizontal line | `st.divider()` |