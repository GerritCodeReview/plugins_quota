// Copyright (C) 2026 The Android Open Source Project
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.googlesource.gerrit.plugins.quota;

import com.google.gerrit.server.git.WorkQueue;
import java.util.regex.Pattern;

public class TaskType {
  public final String taskType;
  protected final Pattern taskRegex;

  public TaskType(String taskType) {
    this.taskType = taskType;
    this.taskRegex = isRegex(taskType) ? Pattern.compile(taskType) : null;
  }

  public boolean isApplicable(WorkQueue.Task<?> task) {
    if (taskRegex != null) {
      return taskRegex.matcher(task.toString()).find();
    }

    return TaskParser.matchesType(task.toString(), taskType);
  }

  private static boolean isRegex(String taskType) {
    return taskType != null && taskType.startsWith("^") && taskType.endsWith("$");
  }
}
