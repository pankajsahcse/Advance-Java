import { Route, Routes } from "react-router-dom"
import MyNavbar from "./components/MyNavbar"
import Home from "./pages/Home"
import Product from "./pages/Product"
import About from "./pages/About"
import Form from "./pages/Form"
import EditForm from "./pages/EditForm"


function App() {

  return (
    <>
      <MyNavbar />

      <Routes>
        
        <Route path="/" element={<Home />} />
        <Route path="/home" element={<Home />} >  </Route>
        <Route path="/product" element={<Product />} >  </Route>
        <Route path="/about" element={<About />} >  </Route>
        <Route path="/form" element={<Form />} >  </Route>

        <Route path="/edit/:id" element= {<EditForm/>} ></Route>

      </Routes>

    </>
  )
}

export default App
