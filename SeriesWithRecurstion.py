def Series(num):
    if(num==11):
        return
    
    Series(num+1)
    print(num)



Series(1)