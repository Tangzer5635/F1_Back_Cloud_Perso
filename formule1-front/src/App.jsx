import { BrowserRouter, Route, Routes } from "react-router-dom";

import Navbar from "./components/layout/Navbar";
import Ecuries from "./pages/Ecuries";
import Home from "./pages/Home";
import Login from "./pages/Login";
import NotFound from "./pages/NotFound";
import Pilotes from "./pages/Pilotes";
import ProtectedRoute from "./routes/ProtectedRoute";

export default function App() {

    return (
        <BrowserRouter>

            <Navbar />

            <Routes>

                <Route path="/" element={<Home />} />
                <Route path="/ecuries" element={<Ecuries />} />
                <Route path="/login" element={<Login />} />

                <Route element={<ProtectedRoute />}>
                    <Route path="/pilotes" element={<Pilotes />} />
                </Route>

                <Route path="*" element={<NotFound />} />

            </Routes>

        </BrowserRouter>
    );
}
