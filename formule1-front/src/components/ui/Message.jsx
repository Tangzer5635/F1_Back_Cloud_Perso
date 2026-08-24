export default function Message({ type = "erreur", children }) {

    if (!children) {
        return null;
    }

    return (
        <div className={`message message-${type}`} role={type === "erreur" ? "alert" : "status"}>
            {children}
        </div>
    );
}
