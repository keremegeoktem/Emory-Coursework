"""
THIS CODE IS MY OWN WORK, IT WAS WRITTEN WITHOUT CONSULTING CODE
WRITTEN BY OTHER STUDENTS OR LARGE LANGUAGE MODELS SUCH AS CHATGPT.
Kerem Ege Oktem
"""
'''
Challenge - Model
    Constructs a pytorch model for a convolutional neural network
'''
import torch
import torch.nn as nn
import torch.nn.functional as F
from math import sqrt

class Challenge(nn.Module):
    def __init__(self, num_classes):
        super(Challenge, self).__init__()

        self.conv1 = nn.Conv2d(3,16, kernel_size=5, stride=2, padding=2)
        self.conv2 = nn.Conv2d(16,32, kernel_size=5, stride=1, padding=2)
        self.conv3 = nn.Conv2d(32,64, kernel_size=5, stride=2, padding=2)
        
        
        self.conv4 = nn.Conv2d(64,64,kernel_size=3, stride=1, padding=1)
        self.conv5 = nn.Conv2d(64,64,kernel_size=3, stride=1, padding=1)


        self.fc1 = nn.Linear(64 * 8 * 8, 128)
        self.fc2 = nn.Linear(128, 64)

        self.dropout = nn.Dropout(p=0.15)
        self.fc_out = nn.Linear(64, num_classes)

        self.init_weights()
    
    def init_weights(self):
        for conv in [self.conv1, self.conv2, self.conv3, self.conv4, self.conv5]:
            C_in = conv.weight.size(1)
            nn.init.normal_(conv.weight, 0.0, 1 / sqrt(conv.kernel_size[0] * conv.kernel_size[1] * C_in))
            nn.init.constant_(conv.bias, 0.0)
        
        for i in [self.fc1, self.fc2, self.fc_out]:
            fan_in = i.weight.size(1)
            nn.init.normal_(i.weight, 0.0, 1/ sqrt(fan_in))
            nn.init.constant_(i.bias, 0.0)

    def forward(self, x):
        x = F.relu(self.conv1(x))
        x = F.relu(self.conv2(x))
        x = F.relu(self.conv3(x))
        x = F.relu(self.conv4(x))
        x = F.relu(self.conv5(x))

        x = x.view(x.size(0), -1)

        x = F.relu(self.fc1(x))
        x = self.dropout(x)

        x = F.relu(self.fc2(x))
        x = self.dropout(x)

        z = self.fc_out(x)
        return z
