/*
 * Copyright 2022 Prasad Madusanka <prasadmupwork@gmail.com>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.upwork.prototype.domain.enums;

/**
 * Sort Direction
 *
 * @author Prasad Madusanka
 * @since 14 June 2022
 */

public enum SortDirection
{
    ASC( "asc" ),
    DESC( "desc" );

    private final String direction;

    SortDirection( String direction )
    {
        this.direction = direction;
    }
}
