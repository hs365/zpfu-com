import UIKit
import YingkeAI

class ViewController: UIViewController {
    
    private var yingke: YingkeAI!
    @IBOutlet weak var messageTableView: UITableView!
    @IBOutlet weak var inputTextField: UITextField!
    
    override func viewDidLoad() {
        super.viewDidLoad()
        
        // 初始化盈客AI SDK
        yingke = YingkeAI(apiKey: "您的API密钥", botId: "您的BotID")
        
        // 设置代理
        yingke.delegate = self
        
        // 监听留资事件
        yingke.onLeadCaptured = { lead in
            print("新留资: \(lead.name ?? ""), \(lead.phone ?? "")")
        }
    }
    
    @IBAction func sendTapped(_ sender: UIButton) {
        guard let text = inputTextField.text, !text.isEmpty else { return }
        yingke.sendMessage(text)
        inputTextField.text = ""
    }
}

// MARK: - YingkeAIDelegate
extension ViewController: YingkeAIDelegate {
    func didReceiveMessage(_ message: Message) {
        DispatchQueue.main.async {
            self.messages.append(message)
            self.messageTableView.reloadData()
        }
    }
}
