def solution(record):
    nick = {}
    for r in record:
        parts = r.split()
        if parts[0] in ('Enter','Change'):
            nick[parts[1]] = parts[2]
    answer = []
    for r in record:
        parts = r.split()
        if parts[0] == 'Enter':
            answer.append(nick[parts[1]] + "님이 들어왔습니다.")
        elif parts[0] == 'Leave':
            answer.append(nick[parts[1]] + "님이 나갔습니다.")
    return answer
            