-module(pythagorean_triplets).
-export([pyth/1]).

pyth(N) ->
    [ {A,B,C} || A <- lists:seq(1, N),
                 B <- lists:seq(1, N - A),
                 C <- lists:seq(1, N - A - B),
                 A*A + B*B == C*C ].
