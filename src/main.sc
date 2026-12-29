require: slotfilling/slotFilling.sc
  module = sys.zb-common
theme: /main
    
    state: Start
        q!: $regex</start>
        a: "Привет! Я бот-помощник. Могу рассказать о погоде и курсах валют. Чем помочь?"
    state: /hello
        intent: /hello
        a: "Привет! Я бот-помощник. Могу рассказать о погоде и курсах валют. Чем помочь?"

    state: /weather
        intent: /weather
        a: "Сегодня переменная облачность, без осадков, температура около +2 градусов."

    state: /currency
        intent: /currency
        a: "Курсы валют на сегодня - доллар 82 рубля, евро 87 рублей."

    state: /NoMatch
        event!: noMatch
        a: "Извините, я не распознал ваш запрос. Я умею рассказывать о погоде и курсах валют."