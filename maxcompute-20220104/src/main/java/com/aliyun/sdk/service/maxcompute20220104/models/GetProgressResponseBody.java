// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetProgressResponseBody} extends {@link TeaModel}
 *
 * <p>GetProgressResponseBody</p>
 */
public class GetProgressResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetProgressResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetProgressResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetProgressResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The paging query results.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetProgressResponseBody build() {
            return new GetProgressResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetProgressResponseBody} extends {@link TeaModel}
     *
     * <p>GetProgressResponseBody</p>
     */
    public static class ObjectList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("partitionDone")
        private Long partitionDone;

        @com.aliyun.core.annotation.NameInMap("partitionTodo")
        private Long partitionTodo;

        @com.aliyun.core.annotation.NameInMap("sizeDone")
        private Long sizeDone;

        @com.aliyun.core.annotation.NameInMap("sizeTodo")
        private Long sizeTodo;

        @com.aliyun.core.annotation.NameInMap("sourceId")
        private Long sourceId;

        @com.aliyun.core.annotation.NameInMap("sourceName")
        private String sourceName;

        @com.aliyun.core.annotation.NameInMap("taskDoing")
        private Long taskDoing;

        @com.aliyun.core.annotation.NameInMap("taskDone")
        private Long taskDone;

        @com.aliyun.core.annotation.NameInMap("taskTodo")
        private Long taskTodo;

        private ObjectList(Builder builder) {
            this.partitionDone = builder.partitionDone;
            this.partitionTodo = builder.partitionTodo;
            this.sizeDone = builder.sizeDone;
            this.sizeTodo = builder.sizeTodo;
            this.sourceId = builder.sourceId;
            this.sourceName = builder.sourceName;
            this.taskDoing = builder.taskDoing;
            this.taskDone = builder.taskDone;
            this.taskTodo = builder.taskTodo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObjectList create() {
            return builder().build();
        }

        /**
         * @return partitionDone
         */
        public Long getPartitionDone() {
            return this.partitionDone;
        }

        /**
         * @return partitionTodo
         */
        public Long getPartitionTodo() {
            return this.partitionTodo;
        }

        /**
         * @return sizeDone
         */
        public Long getSizeDone() {
            return this.sizeDone;
        }

        /**
         * @return sizeTodo
         */
        public Long getSizeTodo() {
            return this.sizeTodo;
        }

        /**
         * @return sourceId
         */
        public Long getSourceId() {
            return this.sourceId;
        }

        /**
         * @return sourceName
         */
        public String getSourceName() {
            return this.sourceName;
        }

        /**
         * @return taskDoing
         */
        public Long getTaskDoing() {
            return this.taskDoing;
        }

        /**
         * @return taskDone
         */
        public Long getTaskDone() {
            return this.taskDone;
        }

        /**
         * @return taskTodo
         */
        public Long getTaskTodo() {
            return this.taskTodo;
        }

        public static final class Builder {
            private Long partitionDone; 
            private Long partitionTodo; 
            private Long sizeDone; 
            private Long sizeTodo; 
            private Long sourceId; 
            private String sourceName; 
            private Long taskDoing; 
            private Long taskDone; 
            private Long taskTodo; 

            private Builder() {
            } 

            private Builder(ObjectList model) {
                this.partitionDone = model.partitionDone;
                this.partitionTodo = model.partitionTodo;
                this.sizeDone = model.sizeDone;
                this.sizeTodo = model.sizeTodo;
                this.sourceId = model.sourceId;
                this.sourceName = model.sourceName;
                this.taskDoing = model.taskDoing;
                this.taskDone = model.taskDone;
                this.taskTodo = model.taskTodo;
            } 

            /**
             * <p>The number of migrated partitions.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder partitionDone(Long partitionDone) {
                this.partitionDone = partitionDone;
                return this;
            }

            /**
             * <p>The number of partitions pending migration.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder partitionTodo(Long partitionTodo) {
                this.partitionTodo = partitionTodo;
                return this;
            }

            /**
             * <p>The amount of migrated data, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1073741824</p>
             */
            public Builder sizeDone(Long sizeDone) {
                this.sizeDone = sizeDone;
                return this;
            }

            /**
             * <p>The amount of data pending migration, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>536870912</p>
             */
            public Builder sizeTodo(Long sizeTodo) {
                this.sizeTodo = sizeTodo;
                return this;
            }

            /**
             * <p>The ID of the data source.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder sourceId(Long sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The name of the data source.</p>
             * 
             * <strong>example:</strong>
             * <p>source_demo</p>
             */
            public Builder sourceName(String sourceName) {
                this.sourceName = sourceName;
                return this;
            }

            /**
             * <p>The number of running migration tasks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder taskDoing(Long taskDoing) {
                this.taskDoing = taskDoing;
                return this;
            }

            /**
             * <p>The number of completed migration tasks.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder taskDone(Long taskDone) {
                this.taskDone = taskDone;
                return this;
            }

            /**
             * <p>The number of pending or failed migration tasks.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder taskTodo(Long taskTodo) {
                this.taskTodo = taskTodo;
                return this;
            }

            public ObjectList build() {
                return new ObjectList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetProgressResponseBody} extends {@link TeaModel}
     *
     * <p>GetProgressResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("objectList")
        private java.util.List<ObjectList> objectList;

        @com.aliyun.core.annotation.NameInMap("pageNum")
        private Integer pageNum;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("total")
        private Integer total;

        private Data(Builder builder) {
            this.objectList = builder.objectList;
            this.pageNum = builder.pageNum;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return objectList
         */
        public java.util.List<ObjectList> getObjectList() {
            return this.objectList;
        }

        /**
         * @return pageNum
         */
        public Integer getPageNum() {
            return this.pageNum;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<ObjectList> objectList; 
            private Integer pageNum; 
            private Integer pageSize; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.objectList = model.objectList;
                this.pageNum = model.pageNum;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * <p>The list of migration progress for each data source.</p>
             */
            public Builder objectList(java.util.List<ObjectList> objectList) {
                this.objectList = objectList;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNum(Integer pageNum) {
                this.pageNum = pageNum;
                return this;
            }

            /**
             * <p>The number of data sources returned on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of data sources that meet the query conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
