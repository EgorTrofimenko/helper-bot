require: slotfilling/slotFilling.sc
  module = sys.zb-common
theme: /main

    state: /hello
        intent: hello
        response: "Привет! Я бот-помощник. Могу рассказать о погоде и курсах валют. Чем помочь?"

    state: /weather
        intent: weather
        response: "Сегодня переменная облачность, без осадков, температура около +2 градусов."

    state: /currency
        intent: currency
        response: "Курсы валют на сегодня - доллар 82 рубля, евро 87 рублей."

    state: /NoMatch
        response: "Извините, я не распознал ваш запрос. Я умею рассказывать о погоде и курсах валют."