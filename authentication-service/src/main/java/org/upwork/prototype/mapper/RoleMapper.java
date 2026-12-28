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

package org.upwork.prototype.mapper;

import org.springframework.stereotype.Component;
import org.upwork.prototype.domain.dto.RoleDTO;
import org.upwork.prototype.entity.OpRole;

/**
 * Role Mapper
 *
 * @author Prasad Madusanka
 * @since 14 June 2022
 */

@Component
public class RoleMapper
{
    public RoleDTO toDto( OpRole opRole )
    {
        RoleDTO role = new RoleDTO();

        role.setId( opRole.getId() );
        role.setName( opRole.getName() );

        return role;
    }

    public OpRole toEntity( RoleDTO role )
    {
        OpRole opRole = new OpRole();

        opRole.setId( role.getId() );
        opRole.setName( role.getName() );

        return opRole;
    }
}
