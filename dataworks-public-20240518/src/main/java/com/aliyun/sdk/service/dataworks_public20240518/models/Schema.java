// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link Schema} extends {@link TeaModel}
 *
 * <p>Schema</p>
 */
public class Schema extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Comment")
    private String comment;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("ModifyTime")
    private Long modifyTime;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("ParentMetaEntityId")
    private String parentMetaEntityId;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private Schema(Builder builder) {
        this.comment = builder.comment;
        this.createTime = builder.createTime;
        this.id = builder.id;
        this.modifyTime = builder.modifyTime;
        this.name = builder.name;
        this.parentMetaEntityId = builder.parentMetaEntityId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Schema create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return modifyTime
     */
    public Long getModifyTime() {
        return this.modifyTime;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return parentMetaEntityId
     */
    public String getParentMetaEntityId() {
        return this.parentMetaEntityId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String comment; 
        private Long createTime; 
        private String id; 
        private Long modifyTime; 
        private String name; 
        private String parentMetaEntityId; 
        private String type; 

        private Builder() {
        } 

        private Builder(Schema model) {
            this.comment = model.comment;
            this.createTime = model.createTime;
            this.id = model.id;
            this.modifyTime = model.modifyTime;
            this.name = model.name;
            this.parentMetaEntityId = model.parentMetaEntityId;
            this.type = model.type;
        } 

        /**
         * <p>The comment.</p>
         * 
         * <strong>example:</strong>
         * <p>test comment</p>
         */
        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        /**
         * <p>The creation time. The value is a UNIX timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1736852168000</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The schema ID. For more information, see <a href="https://help.aliyun.com/document_detail/2880092.html">Concepts related to metadata entities.</a>.</p>
         * <p>The format is <code>${EntityType}:${Instance ID or escaped URL}:${Catalog name}:${Database name}</code>. Use empty strings as placeholders for levels that do not exist.</p>
         * <blockquote>
         * <p> For the MaxCompute type, the instance ID level is represented by an empty string. The database name is the name of the MaxCompute project, which has enabled the schema feature.</p>
         * </blockquote>
         * <p>Examples of common ID formats</p>
         * <p><code>maxcompute-project:::project_name</code> (For MaxCompute projects schema enabled)</p>
         * <p><code>holo-schema:instance_id::database_name:schema_name</code></p>
         * <blockquote>
         * <p><br><code>instance_id</code>: The Hologres instance ID<br>. <code>database_name</code>: The database name<br>. <code>project_name</code>: The MaxCompute project name<br>. <code>schema_name</code>: The schema name.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>maxcompute-schema:123456XXX::test_project:default
         * holo-schema:h-abc123xxx::test_db:test_schema</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The modification time. The value is a UNIX timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1736852168000</p>
         */
        public Builder modifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_db</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The parent entity ID. For more information, see <a href="https://help.aliyun.com/document_detail/2880092.html">Concepts related to metadata entities</a>.</p>
         * <p>The format: <code>${EntityType}:${Instance ID or escaped URL}:${Catalog name}:${Database name}</code>. Use empty strings as placeholders for levels that do not exist.</p>
         * <blockquote>
         * <p> For the MaxCompute type, the instance ID level is represented by an empty string. The database name is the name of the MaxCompute project with schema enabled.</p>
         * </blockquote>
         * <p>Examples of common ParentMetaEntityId formats</p>
         * <p><code>maxcompute-project:::project_name</code> (For MaxCompute projects with schema enabled)</p>
         * <p><code>holo-database:instance_id::database_name</code></p>
         * <blockquote>
         * <p><br><code>instance_id</code>: The Hologres instance ID<br>. <code>database_name</code>: The database name<br>. <code>project_name</code>: The MaxCompute project name.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>maxcompute-project:123456XXX::test_project
         * holo-database:h-abc123xxx::test_db</p>
         */
        public Builder parentMetaEntityId(String parentMetaEntityId) {
            this.parentMetaEntityId = parentMetaEntityId;
            return this;
        }

        /**
         * <p>The type.</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public Schema build() {
            return new Schema(this);
        } 

    } 

}
