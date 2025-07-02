/*
 * Copyright 2016 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */
package com.google.gwt.dev.util.arg;

import com.google.gwt.util.tools.ArgHandlerString;

/**
 * Handles the -bindAddress command line flag.
 */
public class ArgHandlerHost extends ArgHandlerString {

  private static final String HOST_ADDRESS_TAG = "-host";
  public static final String DEFAULT_HOST_ADDRESS = null;

  private final OptionHost options;

  public ArgHandlerHost(OptionHost options) {
    this.options = options;
  }

  @Override
  public String[] getDefaultArgs() {
    return new String[]{HOST_ADDRESS_TAG, DEFAULT_HOST_ADDRESS};
  }

  @Override
  public String getPurpose() {
    return "Specifies the host name for the code server and web server " + "(defaults to -bindAdress)";
  }

  @Override
  public String getTag() {
    return HOST_ADDRESS_TAG;
  }

  @Override
  public String[] getTagArgs() {
    return new String[]{"host-name"};
  }

  @Override
  public boolean setString(String value) {
    options.setHost(value);
    return true;
  }
}
