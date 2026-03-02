class HelloWorld():
    def __init__(self):
        self.message = "Hello World!"

    def say_hello(self):
        print(self.message)

def main():
    hello_world = HelloWorld()
    hello_world.say_hello()
    
if __name__ == "__main__":
    main()