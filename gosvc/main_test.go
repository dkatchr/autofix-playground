package main

import (
	"testing"

	"golang.org/x/text/language"
)

func TestTag(t *testing.T) {
	if language.English.String() != "en" {
		t.Fatal("unexpected tag")
	}
}
