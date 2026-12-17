// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
 *
 * <p>QueryFpShotJobListResponseBody</p>
 */
public class QueryFpShotJobListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FpShotJobList")
    private FpShotJobList fpShotJobList;

    @com.aliyun.core.annotation.NameInMap("NextPageToken")
    private String nextPageToken;

    @com.aliyun.core.annotation.NameInMap("NonExistIds")
    private NonExistIds nonExistIds;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryFpShotJobListResponseBody(Builder builder) {
        this.fpShotJobList = builder.fpShotJobList;
        this.nextPageToken = builder.nextPageToken;
        this.nonExistIds = builder.nonExistIds;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryFpShotJobListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fpShotJobList
     */
    public FpShotJobList getFpShotJobList() {
        return this.fpShotJobList;
    }

    /**
     * @return nextPageToken
     */
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    /**
     * @return nonExistIds
     */
    public NonExistIds getNonExistIds() {
        return this.nonExistIds;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private FpShotJobList fpShotJobList; 
        private String nextPageToken; 
        private NonExistIds nonExistIds; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryFpShotJobListResponseBody model) {
            this.fpShotJobList = model.fpShotJobList;
            this.nextPageToken = model.nextPageToken;
            this.nonExistIds = model.nonExistIds;
            this.requestId = model.requestId;
        } 

        /**
         * FpShotJobList.
         */
        public Builder fpShotJobList(FpShotJobList fpShotJobList) {
            this.fpShotJobList = fpShotJobList;
            return this;
        }

        /**
         * <p>The token for the next page. Record this token and use it in the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>b11c171cced04565b1f38f1ecc39****</p>
         */
        public Builder nextPageToken(String nextPageToken) {
            this.nextPageToken = nextPageToken;
            return this;
        }

        /**
         * NonExistIds.
         */
        public Builder nonExistIds(NonExistIds nonExistIds) {
            this.nonExistIds = nonExistIds;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>25818875-5F78-4A13-BEF6-D7393642CA58</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryFpShotJobListResponseBody build() {
            return new QueryFpShotJobListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpDBId")
        private String fpDBId;

        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private String primaryKey;

        @com.aliyun.core.annotation.NameInMap("SaveType")
        private String saveType;

        private FpShotConfig(Builder builder) {
            this.fpDBId = builder.fpDBId;
            this.primaryKey = builder.primaryKey;
            this.saveType = builder.saveType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotConfig create() {
            return builder().build();
        }

        /**
         * @return fpDBId
         */
        public String getFpDBId() {
            return this.fpDBId;
        }

        /**
         * @return primaryKey
         */
        public String getPrimaryKey() {
            return this.primaryKey;
        }

        /**
         * @return saveType
         */
        public String getSaveType() {
            return this.saveType;
        }

        public static final class Builder {
            private String fpDBId; 
            private String primaryKey; 
            private String saveType; 

            private Builder() {
            } 

            private Builder(FpShotConfig model) {
                this.fpDBId = model.fpDBId;
                this.primaryKey = model.primaryKey;
                this.saveType = model.saveType;
            } 

            /**
             * FpDBId.
             */
            public Builder fpDBId(String fpDBId) {
                this.fpDBId = fpDBId;
                return this;
            }

            /**
             * PrimaryKey.
             */
            public Builder primaryKey(String primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * SaveType.
             */
            public Builder saveType(String saveType) {
                this.saveType = saveType;
                return this;
            }

            public FpShotConfig build() {
                return new FpShotConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class Duplication extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("Start")
        private String start;

        private Duplication(Builder builder) {
            this.duration = builder.duration;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Duplication create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String duration; 
            private String start; 

            private Builder() {
            } 

            private Builder(Duplication model) {
                this.duration = model.duration;
                this.start = model.start;
            } 

            /**
             * Duration.
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * Start.
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public Duplication build() {
                return new Duplication(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class Input extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("Start")
        private String start;

        private Input(Builder builder) {
            this.duration = builder.duration;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Input create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String duration; 
            private String start; 

            private Builder() {
            } 

            private Builder(Input model) {
                this.duration = model.duration;
                this.start = model.start;
            } 

            /**
             * Duration.
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * Start.
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public Input build() {
                return new Input(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotSlice extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duplication")
        private Duplication duplication;

        @com.aliyun.core.annotation.NameInMap("Input")
        private Input input;

        @com.aliyun.core.annotation.NameInMap("Similarity")
        private String similarity;

        private FpShotSlice(Builder builder) {
            this.duplication = builder.duplication;
            this.input = builder.input;
            this.similarity = builder.similarity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotSlice create() {
            return builder().build();
        }

        /**
         * @return duplication
         */
        public Duplication getDuplication() {
            return this.duplication;
        }

        /**
         * @return input
         */
        public Input getInput() {
            return this.input;
        }

        /**
         * @return similarity
         */
        public String getSimilarity() {
            return this.similarity;
        }

        public static final class Builder {
            private Duplication duplication; 
            private Input input; 
            private String similarity; 

            private Builder() {
            } 

            private Builder(FpShotSlice model) {
                this.duplication = model.duplication;
                this.input = model.input;
                this.similarity = model.similarity;
            } 

            /**
             * Duplication.
             */
            public Builder duplication(Duplication duplication) {
                this.duplication = duplication;
                return this;
            }

            /**
             * Input.
             */
            public Builder input(Input input) {
                this.input = input;
                return this;
            }

            /**
             * Similarity.
             */
            public Builder similarity(String similarity) {
                this.similarity = similarity;
                return this;
            }

            public FpShotSlice build() {
                return new FpShotSlice(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotSlices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShotSlice")
        private java.util.List<FpShotSlice> fpShotSlice;

        private FpShotSlices(Builder builder) {
            this.fpShotSlice = builder.fpShotSlice;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotSlices create() {
            return builder().build();
        }

        /**
         * @return fpShotSlice
         */
        public java.util.List<FpShotSlice> getFpShotSlice() {
            return this.fpShotSlice;
        }

        public static final class Builder {
            private java.util.List<FpShotSlice> fpShotSlice; 

            private Builder() {
            } 

            private Builder(FpShotSlices model) {
                this.fpShotSlice = model.fpShotSlice;
            } 

            /**
             * FpShotSlice.
             */
            public Builder fpShotSlice(java.util.List<FpShotSlice> fpShotSlice) {
                this.fpShotSlice = fpShotSlice;
                return this;
            }

            public FpShotSlices build() {
                return new FpShotSlices(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShot extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShotSlices")
        private FpShotSlices fpShotSlices;

        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private String primaryKey;

        @com.aliyun.core.annotation.NameInMap("Similarity")
        private String similarity;

        private FpShot(Builder builder) {
            this.fpShotSlices = builder.fpShotSlices;
            this.primaryKey = builder.primaryKey;
            this.similarity = builder.similarity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShot create() {
            return builder().build();
        }

        /**
         * @return fpShotSlices
         */
        public FpShotSlices getFpShotSlices() {
            return this.fpShotSlices;
        }

        /**
         * @return primaryKey
         */
        public String getPrimaryKey() {
            return this.primaryKey;
        }

        /**
         * @return similarity
         */
        public String getSimilarity() {
            return this.similarity;
        }

        public static final class Builder {
            private FpShotSlices fpShotSlices; 
            private String primaryKey; 
            private String similarity; 

            private Builder() {
            } 

            private Builder(FpShot model) {
                this.fpShotSlices = model.fpShotSlices;
                this.primaryKey = model.primaryKey;
                this.similarity = model.similarity;
            } 

            /**
             * FpShotSlices.
             */
            public Builder fpShotSlices(FpShotSlices fpShotSlices) {
                this.fpShotSlices = fpShotSlices;
                return this;
            }

            /**
             * PrimaryKey.
             */
            public Builder primaryKey(String primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * Similarity.
             */
            public Builder similarity(String similarity) {
                this.similarity = similarity;
                return this;
            }

            public FpShot build() {
                return new FpShot(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class AudioFpShots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShot")
        private java.util.List<FpShot> fpShot;

        private AudioFpShots(Builder builder) {
            this.fpShot = builder.fpShot;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AudioFpShots create() {
            return builder().build();
        }

        /**
         * @return fpShot
         */
        public java.util.List<FpShot> getFpShot() {
            return this.fpShot;
        }

        public static final class Builder {
            private java.util.List<FpShot> fpShot; 

            private Builder() {
            } 

            private Builder(AudioFpShots model) {
                this.fpShot = model.fpShot;
            } 

            /**
             * FpShot.
             */
            public Builder fpShot(java.util.List<FpShot> fpShot) {
                this.fpShot = fpShot;
                return this;
            }

            public AudioFpShots build() {
                return new AudioFpShots(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotSliceDuplication extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("Start")
        private String start;

        private FpShotSliceDuplication(Builder builder) {
            this.duration = builder.duration;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotSliceDuplication create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String duration; 
            private String start; 

            private Builder() {
            } 

            private Builder(FpShotSliceDuplication model) {
                this.duration = model.duration;
                this.start = model.start;
            } 

            /**
             * Duration.
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * Start.
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public FpShotSliceDuplication build() {
                return new FpShotSliceDuplication(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotSliceInput extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("Start")
        private String start;

        private FpShotSliceInput(Builder builder) {
            this.duration = builder.duration;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotSliceInput create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String duration; 
            private String start; 

            private Builder() {
            } 

            private Builder(FpShotSliceInput model) {
                this.duration = model.duration;
                this.start = model.start;
            } 

            /**
             * Duration.
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * Start.
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public FpShotSliceInput build() {
                return new FpShotSliceInput(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotSlicesFpShotSlice extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duplication")
        private FpShotSliceDuplication duplication;

        @com.aliyun.core.annotation.NameInMap("Input")
        private FpShotSliceInput input;

        @com.aliyun.core.annotation.NameInMap("Similarity")
        private String similarity;

        private FpShotSlicesFpShotSlice(Builder builder) {
            this.duplication = builder.duplication;
            this.input = builder.input;
            this.similarity = builder.similarity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotSlicesFpShotSlice create() {
            return builder().build();
        }

        /**
         * @return duplication
         */
        public FpShotSliceDuplication getDuplication() {
            return this.duplication;
        }

        /**
         * @return input
         */
        public FpShotSliceInput getInput() {
            return this.input;
        }

        /**
         * @return similarity
         */
        public String getSimilarity() {
            return this.similarity;
        }

        public static final class Builder {
            private FpShotSliceDuplication duplication; 
            private FpShotSliceInput input; 
            private String similarity; 

            private Builder() {
            } 

            private Builder(FpShotSlicesFpShotSlice model) {
                this.duplication = model.duplication;
                this.input = model.input;
                this.similarity = model.similarity;
            } 

            /**
             * Duplication.
             */
            public Builder duplication(FpShotSliceDuplication duplication) {
                this.duplication = duplication;
                return this;
            }

            /**
             * Input.
             */
            public Builder input(FpShotSliceInput input) {
                this.input = input;
                return this;
            }

            /**
             * Similarity.
             */
            public Builder similarity(String similarity) {
                this.similarity = similarity;
                return this;
            }

            public FpShotSlicesFpShotSlice build() {
                return new FpShotSlicesFpShotSlice(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotFpShotSlices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShotSlice")
        private java.util.List<FpShotSlicesFpShotSlice> fpShotSlice;

        private FpShotFpShotSlices(Builder builder) {
            this.fpShotSlice = builder.fpShotSlice;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotFpShotSlices create() {
            return builder().build();
        }

        /**
         * @return fpShotSlice
         */
        public java.util.List<FpShotSlicesFpShotSlice> getFpShotSlice() {
            return this.fpShotSlice;
        }

        public static final class Builder {
            private java.util.List<FpShotSlicesFpShotSlice> fpShotSlice; 

            private Builder() {
            } 

            private Builder(FpShotFpShotSlices model) {
                this.fpShotSlice = model.fpShotSlice;
            } 

            /**
             * FpShotSlice.
             */
            public Builder fpShotSlice(java.util.List<FpShotSlicesFpShotSlice> fpShotSlice) {
                this.fpShotSlice = fpShotSlice;
                return this;
            }

            public FpShotFpShotSlices build() {
                return new FpShotFpShotSlices(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotsFpShot extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShotSlices")
        private FpShotFpShotSlices fpShotSlices;

        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private String primaryKey;

        @com.aliyun.core.annotation.NameInMap("Similarity")
        private String similarity;

        private FpShotsFpShot(Builder builder) {
            this.fpShotSlices = builder.fpShotSlices;
            this.primaryKey = builder.primaryKey;
            this.similarity = builder.similarity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotsFpShot create() {
            return builder().build();
        }

        /**
         * @return fpShotSlices
         */
        public FpShotFpShotSlices getFpShotSlices() {
            return this.fpShotSlices;
        }

        /**
         * @return primaryKey
         */
        public String getPrimaryKey() {
            return this.primaryKey;
        }

        /**
         * @return similarity
         */
        public String getSimilarity() {
            return this.similarity;
        }

        public static final class Builder {
            private FpShotFpShotSlices fpShotSlices; 
            private String primaryKey; 
            private String similarity; 

            private Builder() {
            } 

            private Builder(FpShotsFpShot model) {
                this.fpShotSlices = model.fpShotSlices;
                this.primaryKey = model.primaryKey;
                this.similarity = model.similarity;
            } 

            /**
             * FpShotSlices.
             */
            public Builder fpShotSlices(FpShotFpShotSlices fpShotSlices) {
                this.fpShotSlices = fpShotSlices;
                return this;
            }

            /**
             * PrimaryKey.
             */
            public Builder primaryKey(String primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * Similarity.
             */
            public Builder similarity(String similarity) {
                this.similarity = similarity;
                return this;
            }

            public FpShotsFpShot build() {
                return new FpShotsFpShot(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShot")
        private java.util.List<FpShotsFpShot> fpShot;

        private FpShots(Builder builder) {
            this.fpShot = builder.fpShot;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShots create() {
            return builder().build();
        }

        /**
         * @return fpShot
         */
        public java.util.List<FpShotsFpShot> getFpShot() {
            return this.fpShot;
        }

        public static final class Builder {
            private java.util.List<FpShotsFpShot> fpShot; 

            private Builder() {
            } 

            private Builder(FpShots model) {
                this.fpShot = model.fpShot;
            } 

            /**
             * FpShot.
             */
            public Builder fpShot(java.util.List<FpShotsFpShot> fpShot) {
                this.fpShot = fpShot;
                return this;
            }

            public FpShots build() {
                return new FpShots(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class InputFragment extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("Start")
        private String start;

        private InputFragment(Builder builder) {
            this.duration = builder.duration;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputFragment create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String duration; 
            private String start; 

            private Builder() {
            } 

            private Builder(InputFragment model) {
                this.duration = model.duration;
                this.start = model.start;
            } 

            /**
             * Duration.
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * Start.
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public InputFragment build() {
                return new InputFragment(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class TextFpShotSlice extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DuplicationText")
        private String duplicationText;

        @com.aliyun.core.annotation.NameInMap("InputFragment")
        private InputFragment inputFragment;

        @com.aliyun.core.annotation.NameInMap("InputText")
        private String inputText;

        @com.aliyun.core.annotation.NameInMap("Similarity")
        private String similarity;

        private TextFpShotSlice(Builder builder) {
            this.duplicationText = builder.duplicationText;
            this.inputFragment = builder.inputFragment;
            this.inputText = builder.inputText;
            this.similarity = builder.similarity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextFpShotSlice create() {
            return builder().build();
        }

        /**
         * @return duplicationText
         */
        public String getDuplicationText() {
            return this.duplicationText;
        }

        /**
         * @return inputFragment
         */
        public InputFragment getInputFragment() {
            return this.inputFragment;
        }

        /**
         * @return inputText
         */
        public String getInputText() {
            return this.inputText;
        }

        /**
         * @return similarity
         */
        public String getSimilarity() {
            return this.similarity;
        }

        public static final class Builder {
            private String duplicationText; 
            private InputFragment inputFragment; 
            private String inputText; 
            private String similarity; 

            private Builder() {
            } 

            private Builder(TextFpShotSlice model) {
                this.duplicationText = model.duplicationText;
                this.inputFragment = model.inputFragment;
                this.inputText = model.inputText;
                this.similarity = model.similarity;
            } 

            /**
             * DuplicationText.
             */
            public Builder duplicationText(String duplicationText) {
                this.duplicationText = duplicationText;
                return this;
            }

            /**
             * InputFragment.
             */
            public Builder inputFragment(InputFragment inputFragment) {
                this.inputFragment = inputFragment;
                return this;
            }

            /**
             * InputText.
             */
            public Builder inputText(String inputText) {
                this.inputText = inputText;
                return this;
            }

            /**
             * Similarity.
             */
            public Builder similarity(String similarity) {
                this.similarity = similarity;
                return this;
            }

            public TextFpShotSlice build() {
                return new TextFpShotSlice(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class TextFpShotSlices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TextFpShotSlice")
        private java.util.List<TextFpShotSlice> textFpShotSlice;

        private TextFpShotSlices(Builder builder) {
            this.textFpShotSlice = builder.textFpShotSlice;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextFpShotSlices create() {
            return builder().build();
        }

        /**
         * @return textFpShotSlice
         */
        public java.util.List<TextFpShotSlice> getTextFpShotSlice() {
            return this.textFpShotSlice;
        }

        public static final class Builder {
            private java.util.List<TextFpShotSlice> textFpShotSlice; 

            private Builder() {
            } 

            private Builder(TextFpShotSlices model) {
                this.textFpShotSlice = model.textFpShotSlice;
            } 

            /**
             * TextFpShotSlice.
             */
            public Builder textFpShotSlice(java.util.List<TextFpShotSlice> textFpShotSlice) {
                this.textFpShotSlice = textFpShotSlice;
                return this;
            }

            public TextFpShotSlices build() {
                return new TextFpShotSlices(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class TextFpShot extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PrimaryKey")
        private String primaryKey;

        @com.aliyun.core.annotation.NameInMap("Similarity")
        private String similarity;

        @com.aliyun.core.annotation.NameInMap("TextFpShotSlices")
        private TextFpShotSlices textFpShotSlices;

        private TextFpShot(Builder builder) {
            this.primaryKey = builder.primaryKey;
            this.similarity = builder.similarity;
            this.textFpShotSlices = builder.textFpShotSlices;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextFpShot create() {
            return builder().build();
        }

        /**
         * @return primaryKey
         */
        public String getPrimaryKey() {
            return this.primaryKey;
        }

        /**
         * @return similarity
         */
        public String getSimilarity() {
            return this.similarity;
        }

        /**
         * @return textFpShotSlices
         */
        public TextFpShotSlices getTextFpShotSlices() {
            return this.textFpShotSlices;
        }

        public static final class Builder {
            private String primaryKey; 
            private String similarity; 
            private TextFpShotSlices textFpShotSlices; 

            private Builder() {
            } 

            private Builder(TextFpShot model) {
                this.primaryKey = model.primaryKey;
                this.similarity = model.similarity;
                this.textFpShotSlices = model.textFpShotSlices;
            } 

            /**
             * PrimaryKey.
             */
            public Builder primaryKey(String primaryKey) {
                this.primaryKey = primaryKey;
                return this;
            }

            /**
             * Similarity.
             */
            public Builder similarity(String similarity) {
                this.similarity = similarity;
                return this;
            }

            /**
             * TextFpShotSlices.
             */
            public Builder textFpShotSlices(TextFpShotSlices textFpShotSlices) {
                this.textFpShotSlices = textFpShotSlices;
                return this;
            }

            public TextFpShot build() {
                return new TextFpShot(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class TextFpShots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TextFpShot")
        private java.util.List<TextFpShot> textFpShot;

        private TextFpShots(Builder builder) {
            this.textFpShot = builder.textFpShot;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextFpShots create() {
            return builder().build();
        }

        /**
         * @return textFpShot
         */
        public java.util.List<TextFpShot> getTextFpShot() {
            return this.textFpShot;
        }

        public static final class Builder {
            private java.util.List<TextFpShot> textFpShot; 

            private Builder() {
            } 

            private Builder(TextFpShots model) {
                this.textFpShot = model.textFpShot;
            } 

            /**
             * TextFpShot.
             */
            public Builder textFpShot(java.util.List<TextFpShot> textFpShot) {
                this.textFpShot = textFpShot;
                return this;
            }

            public TextFpShots build() {
                return new TextFpShots(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AudioFpShots")
        private AudioFpShots audioFpShots;

        @com.aliyun.core.annotation.NameInMap("FpShots")
        private FpShots fpShots;

        @com.aliyun.core.annotation.NameInMap("TextFpShots")
        private TextFpShots textFpShots;

        private FpShotResult(Builder builder) {
            this.audioFpShots = builder.audioFpShots;
            this.fpShots = builder.fpShots;
            this.textFpShots = builder.textFpShots;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotResult create() {
            return builder().build();
        }

        /**
         * @return audioFpShots
         */
        public AudioFpShots getAudioFpShots() {
            return this.audioFpShots;
        }

        /**
         * @return fpShots
         */
        public FpShots getFpShots() {
            return this.fpShots;
        }

        /**
         * @return textFpShots
         */
        public TextFpShots getTextFpShots() {
            return this.textFpShots;
        }

        public static final class Builder {
            private AudioFpShots audioFpShots; 
            private FpShots fpShots; 
            private TextFpShots textFpShots; 

            private Builder() {
            } 

            private Builder(FpShotResult model) {
                this.audioFpShots = model.audioFpShots;
                this.fpShots = model.fpShots;
                this.textFpShots = model.textFpShots;
            } 

            /**
             * AudioFpShots.
             */
            public Builder audioFpShots(AudioFpShots audioFpShots) {
                this.audioFpShots = audioFpShots;
                return this;
            }

            /**
             * FpShots.
             */
            public Builder fpShots(FpShots fpShots) {
                this.fpShots = fpShots;
                return this;
            }

            /**
             * TextFpShots.
             */
            public Builder textFpShots(TextFpShots textFpShots) {
                this.textFpShots = textFpShots;
                return this;
            }

            public FpShotResult build() {
                return new FpShotResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class InputFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bucket")
        private String bucket;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("Object")
        private String object;

        private InputFile(Builder builder) {
            this.bucket = builder.bucket;
            this.location = builder.location;
            this.object = builder.object;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputFile create() {
            return builder().build();
        }

        /**
         * @return bucket
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        public static final class Builder {
            private String bucket; 
            private String location; 
            private String object; 

            private Builder() {
            } 

            private Builder(InputFile model) {
                this.bucket = model.bucket;
                this.location = model.location;
                this.object = model.object;
            } 

            /**
             * Bucket.
             */
            public Builder bucket(String bucket) {
                this.bucket = bucket;
                return this;
            }

            /**
             * Location.
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * Object.
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            public InputFile build() {
                return new InputFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private String finishTime;

        @com.aliyun.core.annotation.NameInMap("FpShotConfig")
        private FpShotConfig fpShotConfig;

        @com.aliyun.core.annotation.NameInMap("FpShotResult")
        private FpShotResult fpShotResult;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Input")
        private String input;

        @com.aliyun.core.annotation.NameInMap("InputFile")
        private InputFile inputFile;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("PipelineId")
        private String pipelineId;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private FpShotJob(Builder builder) {
            this.code = builder.code;
            this.creationTime = builder.creationTime;
            this.duration = builder.duration;
            this.fileId = builder.fileId;
            this.finishTime = builder.finishTime;
            this.fpShotConfig = builder.fpShotConfig;
            this.fpShotResult = builder.fpShotResult;
            this.id = builder.id;
            this.input = builder.input;
            this.inputFile = builder.inputFile;
            this.message = builder.message;
            this.pipelineId = builder.pipelineId;
            this.state = builder.state;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotJob create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return duration
         */
        public Integer getDuration() {
            return this.duration;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return finishTime
         */
        public String getFinishTime() {
            return this.finishTime;
        }

        /**
         * @return fpShotConfig
         */
        public FpShotConfig getFpShotConfig() {
            return this.fpShotConfig;
        }

        /**
         * @return fpShotResult
         */
        public FpShotResult getFpShotResult() {
            return this.fpShotResult;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return input
         */
        public String getInput() {
            return this.input;
        }

        /**
         * @return inputFile
         */
        public InputFile getInputFile() {
            return this.inputFile;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return pipelineId
         */
        public String getPipelineId() {
            return this.pipelineId;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String code; 
            private String creationTime; 
            private Integer duration; 
            private String fileId; 
            private String finishTime; 
            private FpShotConfig fpShotConfig; 
            private FpShotResult fpShotResult; 
            private String id; 
            private String input; 
            private InputFile inputFile; 
            private String message; 
            private String pipelineId; 
            private String state; 
            private String userData; 

            private Builder() {
            } 

            private Builder(FpShotJob model) {
                this.code = model.code;
                this.creationTime = model.creationTime;
                this.duration = model.duration;
                this.fileId = model.fileId;
                this.finishTime = model.finishTime;
                this.fpShotConfig = model.fpShotConfig;
                this.fpShotResult = model.fpShotResult;
                this.id = model.id;
                this.input = model.input;
                this.inputFile = model.inputFile;
                this.message = model.message;
                this.pipelineId = model.pipelineId;
                this.state = model.state;
                this.userData = model.userData;
            } 

            /**
             * Code.
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * CreationTime.
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * Duration.
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * FileId.
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * FinishTime.
             */
            public Builder finishTime(String finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * FpShotConfig.
             */
            public Builder fpShotConfig(FpShotConfig fpShotConfig) {
                this.fpShotConfig = fpShotConfig;
                return this;
            }

            /**
             * FpShotResult.
             */
            public Builder fpShotResult(FpShotResult fpShotResult) {
                this.fpShotResult = fpShotResult;
                return this;
            }

            /**
             * Id.
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * Input.
             */
            public Builder input(String input) {
                this.input = input;
                return this;
            }

            /**
             * InputFile.
             */
            public Builder inputFile(InputFile inputFile) {
                this.inputFile = inputFile;
                return this;
            }

            /**
             * Message.
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * PipelineId.
             */
            public Builder pipelineId(String pipelineId) {
                this.pipelineId = pipelineId;
                return this;
            }

            /**
             * State.
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * UserData.
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public FpShotJob build() {
                return new FpShotJob(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class FpShotJobList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FpShotJob")
        private java.util.List<FpShotJob> fpShotJob;

        private FpShotJobList(Builder builder) {
            this.fpShotJob = builder.fpShotJob;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FpShotJobList create() {
            return builder().build();
        }

        /**
         * @return fpShotJob
         */
        public java.util.List<FpShotJob> getFpShotJob() {
            return this.fpShotJob;
        }

        public static final class Builder {
            private java.util.List<FpShotJob> fpShotJob; 

            private Builder() {
            } 

            private Builder(FpShotJobList model) {
                this.fpShotJob = model.fpShotJob;
            } 

            /**
             * FpShotJob.
             */
            public Builder fpShotJob(java.util.List<FpShotJob> fpShotJob) {
                this.fpShotJob = fpShotJob;
                return this;
            }

            public FpShotJobList build() {
                return new FpShotJobList(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryFpShotJobListResponseBody} extends {@link TeaModel}
     *
     * <p>QueryFpShotJobListResponseBody</p>
     */
    public static class NonExistIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("String")
        private java.util.List<String> string;

        private NonExistIds(Builder builder) {
            this.string = builder.string;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NonExistIds create() {
            return builder().build();
        }

        /**
         * @return string
         */
        public java.util.List<String> getString() {
            return this.string;
        }

        public static final class Builder {
            private java.util.List<String> string; 

            private Builder() {
            } 

            private Builder(NonExistIds model) {
                this.string = model.string;
            } 

            /**
             * String.
             */
            public Builder string(java.util.List<String> string) {
                this.string = string;
                return this;
            }

            public NonExistIds build() {
                return new NonExistIds(this);
            } 

        } 

    }
}
