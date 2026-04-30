resource "aws_instance" "web" {
  ami           = "ami-abc123"
  instance_type = "t2.micro"
  tags = {
    Name = "web-server"
  }
}

resource "aws_security_group" "web_sg" {
  name = "web-sg"
  ingress {
    from_port = 80
    to_port   = 80
    protocol  = "tcp"
  }
}
