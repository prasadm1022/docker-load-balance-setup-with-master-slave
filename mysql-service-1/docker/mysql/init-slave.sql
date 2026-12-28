-- Copyright 2022 Prasad Madusanka <prasadmupwork@gmail.com>
-- SPDX-License-Identifier: Apache-2.0

-- synchronization settings
CHANGE MASTER TO
    MASTER_HOST='database-master',
    MASTER_PORT=7010,
    MASTER_USER='replication_user',
    MASTER_PASSWORD='replication_pwd';

-- start synchronization
START SLAVE;

-- view slave node status command "SHOW SLAVE STATUS"