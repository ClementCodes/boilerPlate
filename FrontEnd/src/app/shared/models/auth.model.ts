export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  access_token: string;
}

export interface RegisterRequest {
  username: string;
  password: string;
  roles: string[];
}

export interface RegisterResponse {
  access_token: string;
}
