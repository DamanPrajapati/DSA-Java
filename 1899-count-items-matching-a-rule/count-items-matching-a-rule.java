class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int count = 0;
        int n = items.size();
        if(ruleKey.equals("type")){
            for(int i = 0;i<n;i++){
                for(int j = 0;j<1;j++){
                    String item = items.get(i).get(j);
                    if(item.equals(ruleValue)){
                        count++;
                    }
                }
            }
        }
        else if(ruleKey.equals("color")){
            for(int i = 0;i<n;i++){
                for(int j = 1;j<2;j++){
                    String item = items.get(i).get(j);
                    if(item.equals(ruleValue)){
                        count++;
                    }
                }
            }
        }
        else if(ruleKey.equals("name")){
            for(int i = 0;i<n;i++){
                for(int j = 2;j<3;j++){
                    String item = items.get(i).get(j);
                    if(item.equals(ruleValue)){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}