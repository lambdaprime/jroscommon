/*
 * Copyright 2025 jrosclient project
 * 
 * Website: https://github.com/lambdaprime/jroscommon
 * 
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *     http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package id.jroscommon;

import static id.jroscommon.RosVersion.ANY;
import static id.jroscommon.RosVersion.ROS1;
import static id.jroscommon.RosVersion.ROS2;

/**
 * @author lambdaprime intid@protonmail.com
 */
public enum RosRelease {
    UNKNOWN(ANY),
    ROS1_MELODIC(ROS1),
    ROS1_NOETIC(ROS1),
    ROS2_HUMBLE(ROS2),
    ROS2_JAZZY(ROS2),
    ROS2_LYRICAL(ROS2);

    private RosVersion version;

    private RosRelease(RosVersion version) {
        this.version = version;
    }

    public RosVersion getVersion() {
        return version;
    }

    public static RosRelease fromEnv() {
        return switch (System.getenv().getOrDefault("ROS_DISTRO", "").toLowerCase()) {
            case "melodic" -> ROS1_MELODIC;
            case "noetic" -> ROS1_NOETIC;
            case "humble" -> ROS2_HUMBLE;
            case "jazzy" -> ROS2_JAZZY;
            case "lyrical" -> ROS2_LYRICAL;
            default -> UNKNOWN;
        };
    }
}
