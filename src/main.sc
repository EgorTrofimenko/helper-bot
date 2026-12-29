require: slotfilling/slotFilling.sc
  module = sys.zb-common
theme: /main

    state: /hello
        intent: hello
        Привет! Я бот-помощник. Могу рассказать о погоде и курсах валют. Чем помочь?

    state: /weather
        intent: weather
        Сегодня переменная облачность, без осадков, температура около +2 градусов.
    
    state: /currency
        intent: currency
        Курсы валют на сегодня: доллар - 82 рубля, евро - 87 рублей.
    
    state: /NoMatch
        Извините, я не распознал ваш запрос. Я умею рассказывать о погоде и курсах валют.
        


